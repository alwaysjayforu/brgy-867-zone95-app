const jwt = require('jsonwebtoken');
const User = require('../models/User');

const auth = async (req, res, next) => {
    try {
        const token = req.header('Authorization')?.replace('Bearer ', '');
        
        if (!token) {
            return res.status(401).json({
                success: false,
                message: 'No token provided, authorization denied'
            });
        }

        const decoded = jwt.verify(token, process.env.JWT_SECRET);
        const user = await User.findById(decoded.userId).select('-password');
        
        if (!user || !user.isActive) {
            return res.status(401).json({
                success: false,
                message: 'Token is not valid or user is inactive'
            });
        }

        req.user = {
            userId: user._id,
            userType: user.userType,
            email: user.email
        };
        
        next();
    } catch (error) {
        console.error('Auth middleware error:', error);
        res.status(401).json({
            success: false,
            message: 'Token is not valid'
        });
    }
};

// Middleware to check if user is admin or official
const requireAdminOrOfficial = (req, res, next) => {
    if (req.user.userType === 'ADMIN' || req.user.userType === 'OFFICIAL') {
        next();
    } else {
        res.status(403).json({
            success: false,
            message: 'Access denied. Admin or Official privileges required.'
        });
    }
};

// Middleware to check if user is admin
const requireAdmin = (req, res, next) => {
    if (req.user.userType === 'ADMIN') {
        next();
    } else {
        res.status(403).json({
            success: false,
            message: 'Access denied. Admin privileges required.'
        });
    }
};

module.exports = { auth, requireAdminOrOfficial, requireAdmin };

