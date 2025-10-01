const mongoose = require('mongoose');

const announcementSchema = new mongoose.Schema({
    title: {
        type: String,
        required: true,
        trim: true
    },
    content: {
        type: String,
        required: true,
        trim: true
    },
    type: {
        type: String,
        enum: ['GENERAL', 'EMERGENCY', 'EVENT', 'NOTICE'],
        default: 'GENERAL'
    },
    priority: {
        type: String,
        enum: ['LOW', 'NORMAL', 'HIGH', 'URGENT'],
        default: 'NORMAL'
    },
    authorId: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'User',
        required: true
    },
    authorName: {
        type: String,
        required: true,
        trim: true
    },
    isActive: {
        type: Boolean,
        default: true
    },
    imageUrl: {
        type: String,
        default: null
    },
    attachments: [{
        name: String,
        url: String,
        type: String,
        size: Number
    }],
    tags: [{
        type: String,
        trim: true
    }],
    targetAudience: {
        type: String,
        enum: ['ALL', 'RESIDENTS', 'OFFICIALS'],
        default: 'ALL'
    },
    scheduledAt: {
        type: Date,
        default: null
    },
    expiresAt: {
        type: Date,
        default: null
    }
}, {
    timestamps: true
});

// Index for efficient queries
announcementSchema.index({ type: 1, priority: 1, createdAt: -1 });
announcementSchema.index({ isActive: 1, createdAt: -1 });
announcementSchema.index({ authorId: 1, createdAt: -1 });

module.exports = mongoose.model('Announcement', announcementSchema);

