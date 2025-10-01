const express = require('express');
const { body, validationResult, query } = require('express-validator');
const Announcement = require('../models/Announcement');
const { auth, requireAdminOrOfficial } = require('../middleware/auth');

const router = express.Router();

// @route   GET /api/announcements
// @desc    Get all announcements
// @access  Public
router.get('/', [
    query('type').optional().isIn(['GENERAL', 'EMERGENCY', 'EVENT', 'NOTICE']),
    query('priority').optional().isIn(['LOW', 'NORMAL', 'HIGH', 'URGENT']),
    query('page').optional().isInt({ min: 1 }),
    query('limit').optional().isInt({ min: 1, max: 100 })
], async (req, res) => {
    try {
        const errors = validationResult(req);
        if (!errors.isEmpty()) {
            return res.status(400).json({
                success: false,
                message: 'Validation failed',
                errors: errors.array()
            });
        }

        const { type, priority, page = 1, limit = 10 } = req.query;
        const filter = { isActive: true };

        if (type) filter.type = type;
        if (priority) filter.priority = priority;

        const skip = (page - 1) * limit;
        
        const announcements = await Announcement.find(filter)
            .sort({ createdAt: -1 })
            .skip(skip)
            .limit(parseInt(limit))
            .populate('authorId', 'name email');

        const total = await Announcement.countDocuments(filter);

        res.json({
            success: true,
            data: {
                announcements,
                pagination: {
                    currentPage: parseInt(page),
                    totalPages: Math.ceil(total / limit),
                    totalItems: total,
                    itemsPerPage: parseInt(limit)
                }
            }
        });
    } catch (error) {
        console.error('Get announcements error:', error);
        res.status(500).json({
            success: false,
            message: 'Server error'
        });
    }
});

// @route   GET /api/announcements/emergency
// @desc    Get emergency announcements
// @access  Public
router.get('/emergency', async (req, res) => {
    try {
        const announcements = await Announcement.find({
            type: 'EMERGENCY',
            isActive: true
        })
        .sort({ priority: -1, createdAt: -1 })
        .populate('authorId', 'name email');

        res.json({
            success: true,
            data: { announcements }
        });
    } catch (error) {
        console.error('Get emergency announcements error:', error);
        res.status(500).json({
            success: false,
            message: 'Server error'
        });
    }
});

// @route   GET /api/announcements/:id
// @desc    Get announcement by ID
// @access  Public
router.get('/:id', async (req, res) => {
    try {
        const announcement = await Announcement.findById(req.params.id)
            .populate('authorId', 'name email');

        if (!announcement) {
            return res.status(404).json({
                success: false,
                message: 'Announcement not found'
            });
        }

        res.json({
            success: true,
            data: { announcement }
        });
    } catch (error) {
        console.error('Get announcement error:', error);
        res.status(500).json({
            success: false,
            message: 'Server error'
        });
    }
});

// @route   POST /api/announcements
// @desc    Create new announcement
// @access  Private (Admin/Official)
router.post('/', auth, requireAdminOrOfficial, [
    body('title').trim().isLength({ min: 5, max: 200 }),
    body('content').trim().isLength({ min: 10 }),
    body('type').isIn(['GENERAL', 'EMERGENCY', 'EVENT', 'NOTICE']),
    body('priority').isIn(['LOW', 'NORMAL', 'HIGH', 'URGENT']),
    body('targetAudience').optional().isIn(['ALL', 'RESIDENTS', 'OFFICIALS'])
], async (req, res) => {
    try {
        const errors = validationResult(req);
        if (!errors.isEmpty()) {
            return res.status(400).json({
                success: false,
                message: 'Validation failed',
                errors: errors.array()
            });
        }

        const {
            title,
            content,
            type,
            priority,
            targetAudience = 'ALL',
            imageUrl,
            attachments = [],
            tags = [],
            scheduledAt,
            expiresAt
        } = req.body;

        const announcement = new Announcement({
            title,
            content,
            type,
            priority,
            targetAudience,
            authorId: req.user.userId,
            authorName: req.user.name || 'Unknown',
            imageUrl,
            attachments,
            tags,
            scheduledAt: scheduledAt ? new Date(scheduledAt) : null,
            expiresAt: expiresAt ? new Date(expiresAt) : null
        });

        await announcement.save();
        await announcement.populate('authorId', 'name email');

        res.status(201).json({
            success: true,
            message: 'Announcement created successfully',
            data: { announcement }
        });
    } catch (error) {
        console.error('Create announcement error:', error);
        res.status(500).json({
            success: false,
            message: 'Server error'
        });
    }
});

// @route   PUT /api/announcements/:id
// @desc    Update announcement
// @access  Private (Admin/Official)
router.put('/:id', auth, requireAdminOrOfficial, [
    body('title').optional().trim().isLength({ min: 5, max: 200 }),
    body('content').optional().trim().isLength({ min: 10 }),
    body('type').optional().isIn(['GENERAL', 'EMERGENCY', 'EVENT', 'NOTICE']),
    body('priority').optional().isIn(['LOW', 'NORMAL', 'HIGH', 'URGENT']),
    body('targetAudience').optional().isIn(['ALL', 'RESIDENTS', 'OFFICIALS'])
], async (req, res) => {
    try {
        const errors = validationResult(req);
        if (!errors.isEmpty()) {
            return res.status(400).json({
                success: false,
                message: 'Validation failed',
                errors: errors.array()
            });
        }

        const announcement = await Announcement.findById(req.params.id);
        if (!announcement) {
            return res.status(404).json({
                success: false,
                message: 'Announcement not found'
            });
        }

        // Check if user is the author or admin
        if (announcement.authorId.toString() !== req.user.userId && req.user.userType !== 'ADMIN') {
            return res.status(403).json({
                success: false,
                message: 'Not authorized to update this announcement'
            });
        }

        const updateData = req.body;
        if (updateData.scheduledAt) updateData.scheduledAt = new Date(updateData.scheduledAt);
        if (updateData.expiresAt) updateData.expiresAt = new Date(updateData.expiresAt);

        const updatedAnnouncement = await Announcement.findByIdAndUpdate(
            req.params.id,
            updateData,
            { new: true, runValidators: true }
        ).populate('authorId', 'name email');

        res.json({
            success: true,
            message: 'Announcement updated successfully',
            data: { announcement: updatedAnnouncement }
        });
    } catch (error) {
        console.error('Update announcement error:', error);
        res.status(500).json({
            success: false,
            message: 'Server error'
        });
    }
});

// @route   DELETE /api/announcements/:id
// @desc    Delete announcement
// @access  Private (Admin/Official)
router.delete('/:id', auth, requireAdminOrOfficial, async (req, res) => {
    try {
        const announcement = await Announcement.findById(req.params.id);
        if (!announcement) {
            return res.status(404).json({
                success: false,
                message: 'Announcement not found'
            });
        }

        // Check if user is the author or admin
        if (announcement.authorId.toString() !== req.user.userId && req.user.userType !== 'ADMIN') {
            return res.status(403).json({
                success: false,
                message: 'Not authorized to delete this announcement'
            });
        }

        // Soft delete by setting isActive to false
        announcement.isActive = false;
        await announcement.save();

        res.json({
            success: true,
            message: 'Announcement deleted successfully'
        });
    } catch (error) {
        console.error('Delete announcement error:', error);
        res.status(500).json({
            success: false,
            message: 'Server error'
        });
    }
});

module.exports = router;

