const mongoose = require('mongoose');

const officialSchema = new mongoose.Schema({
    name: {
        type: String,
        required: true,
        trim: true
    },
    position: {
        type: String,
        required: true,
        trim: true
    },
    department: {
        type: String,
        required: true,
        trim: true
    },
    contactNumber: {
        type: String,
        required: true,
        trim: true
    },
    email: {
        type: String,
        required: true,
        trim: true,
        lowercase: true
    },
    officeHours: {
        type: String,
        required: true,
        trim: true
    },
    officeLocation: {
        type: String,
        required: true,
        trim: true
    },
    profileImageUrl: {
        type: String,
        default: null
    },
    isActive: {
        type: Boolean,
        default: true
    },
    userId: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'User',
        default: null
    },
    bio: {
        type: String,
        default: null,
        trim: true
    },
    specializations: [{
        type: String,
        trim: true
    }],
    socialMedia: {
        facebook: String,
        twitter: String,
        linkedin: String
    }
}, {
    timestamps: true
});

// Index for efficient queries
officialSchema.index({ department: 1, isActive: 1 });
officialSchema.index({ position: 1, isActive: 1 });
officialSchema.index({ name: 1, isActive: 1 });

module.exports = mongoose.model('Official', officialSchema);

