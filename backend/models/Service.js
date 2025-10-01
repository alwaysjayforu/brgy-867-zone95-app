const mongoose = require('mongoose');

const serviceSchema = new mongoose.Schema({
    name: {
        type: String,
        required: true,
        trim: true
    },
    description: {
        type: String,
        required: true,
        trim: true
    },
    requirements: [{
        type: String,
        trim: true
    }],
    process: [{
        step: Number,
        description: String
    }],
    fees: {
        type: String,
        required: true,
        trim: true
    },
    processingTime: {
        type: String,
        required: true,
        trim: true
    },
    responsibleOfficial: {
        type: String,
        required: true,
        trim: true
    },
    responsibleOfficialId: {
        type: mongoose.Schema.Types.ObjectId,
        ref: 'Official',
        default: null
    },
    officeLocation: {
        type: String,
        required: true,
        trim: true
    },
    isAvailable: {
        type: Boolean,
        default: true
    },
    category: {
        type: String,
        enum: ['CIVIC', 'HEALTH', 'EDUCATION', 'SOCIAL', 'BUSINESS', 'OTHER'],
        default: 'CIVIC'
    },
    documents: [{
        name: String,
        description: String,
        isRequired: Boolean,
        format: String
    }],
    contactInfo: {
        phone: String,
        email: String,
        officeHours: String
    },
    onlineApplication: {
        isAvailable: {
            type: Boolean,
            default: false
        },
        formUrl: String,
        instructions: String
    },
    tags: [{
        type: String,
        trim: true
    }]
}, {
    timestamps: true
});

// Index for efficient queries
serviceSchema.index({ category: 1, isAvailable: 1 });
serviceSchema.index({ name: 1, isAvailable: 1 });
serviceSchema.index({ tags: 1, isAvailable: 1 });

module.exports = mongoose.model('Service', serviceSchema);

