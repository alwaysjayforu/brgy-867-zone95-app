import React from 'react';
import {
  Box,
  Grid,
  Card,
  CardContent,
  Typography,
  Paper,
  List,
  ListItem,
  ListItemText,
  ListItemIcon,
  Chip,
} from '@mui/material';
import {
  Announcements as AnnouncementsIcon,
  Report as ReportIcon,
  People as PeopleIcon,
  Business as BusinessIcon,
  Warning as WarningIcon,
  CheckCircle as CheckCircleIcon,
  Pending as PendingIcon,
} from '@mui/icons-material';
import { useQuery } from 'react-query';
import { api } from '../services/api';

const Dashboard: React.FC = () => {
  const { data: stats, isLoading: statsLoading } = useQuery('dashboard-stats', async () => {
    const [announcementsRes, reportsRes, officialsRes, servicesRes] = await Promise.all([
      api.get('/announcements?limit=5'),
      api.get('/reports?limit=10'),
      api.get('/officials'),
      api.get('/services'),
    ]);

    return {
      announcements: announcementsRes.data.data.announcements,
      reports: reportsRes.data.data.reports,
      officials: officialsRes.data.data.officials,
      services: servicesRes.data.data.services,
    };
  });

  const emergencyAnnouncements = stats?.announcements.filter(
    (announcement: any) => announcement.type === 'EMERGENCY'
  ) || [];

  const pendingReports = stats?.reports.filter(
    (report: any) => report.status === 'PENDING'
  ) || [];

  const recentReports = stats?.reports.slice(0, 5) || [];

  if (statsLoading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="400px">
        <Typography>Loading dashboard...</Typography>
      </Box>
    );
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>
        Dashboard
      </Typography>
      <Typography variant="subtitle1" color="text.secondary" gutterBottom>
        Welcome to Brgy. 867 Zone 95 Official Dashboard
      </Typography>

      <Grid container spacing={3} sx={{ mt: 2 }}>
        {/* Statistics Cards */}
        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <AnnouncementsIcon color="primary" sx={{ mr: 2, fontSize: 40 }} />
                <Box>
                  <Typography variant="h4">{stats?.announcements.length || 0}</Typography>
                  <Typography color="text.secondary">Announcements</Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <ReportIcon color="secondary" sx={{ mr: 2, fontSize: 40 }} />
                <Box>
                  <Typography variant="h4">{stats?.reports.length || 0}</Typography>
                  <Typography color="text.secondary">Total Reports</Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <PeopleIcon color="success" sx={{ mr: 2, fontSize: 40 }} />
                <Box>
                  <Typography variant="h4">{stats?.officials.length || 0}</Typography>
                  <Typography color="text.secondary">Officials</Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <BusinessIcon color="warning" sx={{ mr: 2, fontSize: 40 }} />
                <Box>
                  <Typography variant="h4">{stats?.services.length || 0}</Typography>
                  <Typography color="text.secondary">Services</Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        {/* Emergency Announcements */}
        {emergencyAnnouncements.length > 0 && (
          <Grid item xs={12} md={6}>
            <Paper sx={{ p: 2 }}>
              <Typography variant="h6" gutterBottom color="error">
                <WarningIcon sx={{ mr: 1, verticalAlign: 'middle' }} />
                Emergency Announcements
              </Typography>
              <List>
                {emergencyAnnouncements.map((announcement: any) => (
                  <ListItem key={announcement._id}>
                    <ListItemIcon>
                      <WarningIcon color="error" />
                    </ListItemIcon>
                    <ListItemText
                      primary={announcement.title}
                      secondary={announcement.content.substring(0, 100) + '...'}
                    />
                    <Chip
                      label={announcement.priority}
                      color={announcement.priority === 'URGENT' ? 'error' : 'warning'}
                      size="small"
                    />
                  </ListItem>
                ))}
              </List>
            </Paper>
          </Grid>
        )}

        {/* Recent Reports */}
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>
              Recent Reports
            </Typography>
            <List>
              {recentReports.map((report: any) => (
                <ListItem key={report._id}>
                  <ListItemIcon>
                    {report.status === 'RESOLVED' ? (
                      <CheckCircleIcon color="success" />
                    ) : (
                      <PendingIcon color="warning" />
                    )}
                  </ListItemIcon>
                  <ListItemText
                    primary={report.title}
                    secondary={`${report.type} - ${report.location}`}
                  />
                  <Chip
                    label={report.status}
                    color={
                      report.status === 'RESOLVED'
                        ? 'success'
                        : report.status === 'PENDING'
                        ? 'warning'
                        : 'default'
                    }
                    size="small"
                  />
                </ListItem>
              ))}
            </List>
          </Paper>
        </Grid>

        {/* Pending Reports Summary */}
        <Grid item xs={12}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>
              Pending Reports Summary
            </Typography>
            <Typography variant="body1" color="text.secondary">
              You have {pendingReports.length} pending reports that require attention.
            </Typography>
            {pendingReports.length > 0 && (
              <Typography variant="body2" color="warning.main" sx={{ mt: 1 }}>
                Please review and assign these reports to appropriate officials.
              </Typography>
            )}
          </Paper>
        </Grid>
      </Grid>
    </Box>
  );
};

export default Dashboard;

