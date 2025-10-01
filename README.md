# Brgy. 867 Zone 95 District VI Mobile and Web Application

A comprehensive mobile and web application system for Brgy. 867 Zone 95 District VI, designed to improve communication between residents and barangay officials, streamline report management, and provide easy access to barangay services.

## 🏗️ System Architecture

The system consists of three main components:

1. **Android Mobile App** - For residents to view announcements, submit reports, and access directory
2. **Web Dashboard** - For barangay officials to manage announcements, reports, and services
3. **Backend API** - Node.js/Express server with MongoDB database

## 📱 Features

### For Residents (Mobile App)
- View announcements and emergency alerts
- Submit reports (crime, waste, missing persons, etc.)
- Access barangay directory and services
- Receive push notifications
- Track report status

### For Officials (Web Dashboard)
- Create and manage announcements
- Review and assign reports
- Manage official directory
- Update services information
- View analytics and statistics

## 🚀 Quick Start

### Prerequisites
- Node.js 18+ and npm
- Android Studio (for mobile development)
- MongoDB (local or Atlas)
- Firebase project (for authentication and notifications)

### 1. Backend Setup

```bash
cd backend
npm install
cp env.example .env
# Edit .env with your configuration
npm run dev
```

### 2. Android App Setup

1. Open Android Studio
2. Open the `app` folder in Android Studio
3. Sync Gradle files
4. Add your Firebase configuration:
   - Download `google-services.json` from Firebase Console
   - Place it in `app/` directory
5. Build and run the app

### 3. Web Dashboard Setup

```bash
cd web-dashboard
npm install
npm start
```

## 🔧 Configuration

### Backend Environment Variables

Create a `.env` file in the backend directory:

```env
PORT=3000
NODE_ENV=development
MONGODB_URI=mongodb://localhost:27017/brgy_forevermore
JWT_SECRET=your-super-secret-jwt-key
FIREBASE_PROJECT_ID=your-firebase-project-id
# ... other Firebase config
```

### Firebase Setup

1. Create a Firebase project
2. Enable Authentication, Firestore, and Cloud Messaging
3. Download configuration files:
   - `google-services.json` for Android
   - Service account key for backend

## 📊 Database Schema

### Collections
- **users** - User accounts (residents, officials, admins)
- **announcements** - Barangay announcements and alerts
- **reports** - Resident reports and issues
- **officials** - Barangay officials directory
- **services** - Available barangay services

## 🔐 Authentication

The system uses JWT tokens for authentication with role-based access control:
- **RESIDENT** - Can view announcements, submit reports, access directory
- **OFFICIAL** - Can manage announcements, review reports, update directory
- **ADMIN** - Full system access

## 📱 Mobile App Features

### Screens
- **Home** - Dashboard with quick actions and recent announcements
- **Announcements** - List of all announcements with filtering
- **Reports** - Submit and track reports
- **Directory** - Officials and services directory
- **Profile** - User profile and settings

### Technologies
- **Kotlin** - Programming language
- **Jetpack Compose** - Modern UI toolkit
- **Hilt** - Dependency injection
- **Firebase** - Backend services
- **Retrofit** - HTTP client
- **Room** - Local database

## 🌐 Web Dashboard Features

### Pages
- **Dashboard** - Overview and statistics
- **Announcements** - Create and manage announcements
- **Reports** - Review and assign reports
- **Officials** - Manage officials directory
- **Services** - Update services information
- **Profile** - User profile management

### Technologies
- **React** - Frontend framework
- **TypeScript** - Type safety
- **Material-UI** - Component library
- **React Query** - Data fetching
- **React Router** - Navigation

## 🔄 API Endpoints

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - User login
- `GET /api/auth/me` - Get current user
- `PUT /api/auth/me` - Update user profile

### Announcements
- `GET /api/announcements` - Get all announcements
- `POST /api/announcements` - Create announcement (Officials only)
- `PUT /api/announcements/:id` - Update announcement
- `DELETE /api/announcements/:id` - Delete announcement

### Reports
- `GET /api/reports` - Get all reports
- `POST /api/reports` - Submit new report
- `PUT /api/reports/:id` - Update report status
- `GET /api/reports/user/:userId` - Get user's reports

### Officials & Services
- `GET /api/officials` - Get officials directory
- `POST /api/officials` - Add official (Admin only)
- `GET /api/services` - Get services list
- `POST /api/services` - Add service (Admin only)

## 📱 Push Notifications

The system supports push notifications for:
- Emergency announcements
- Report status updates
- Important notices

## 🚀 Deployment

### Backend
- Deploy to Heroku, AWS, or DigitalOcean
- Set up MongoDB Atlas for production database
- Configure environment variables

### Mobile App
- Build APK for distribution
- Upload to Google Play Store
- Configure Firebase for production

### Web Dashboard
- Build for production: `npm run build`
- Deploy to Netlify, Vercel, or similar
- Configure API endpoints

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For support and questions:
- Email: support@brgyforevermore.com
- Phone: +63 XXX XXX XXXX

## 🎯 Future Enhancements

- iOS mobile app
- Real-time chat system
- Document management
- Payment integration
- Advanced analytics
- Multi-language support

---

**Brgy. Forevermore** - Connecting residents and officials for a better community.

