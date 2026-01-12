import React, { useEffect, useState, Suspense } from 'react';
import axios from 'axios';
import { Box, Typography, Grid, Paper } from '@mui/material';

// Lazy load the Angular micro‑frontend exposed via module federation
const AdminApp = React.lazy(() => import('adminAngular/App').catch(() => ({ default: () => <div>Admin module unavailable</div> })));

const Dashboard = () => {
  const [ordersCount, setOrdersCount] = useState(0);
  const [usersCount, setUsersCount] = useState(0);
  const [metricsCount, setMetricsCount] = useState(0);

  useEffect(() => {
    const token = localStorage.getItem('token');
    axios.defaults.headers.common['Authorization'] = `Bearer ${token}`;
    // Fetch orders
    axios
      .get('http://localhost:8083/api/orders', { validateStatus: (s) => s < 500 })
      .then((res) => setOrdersCount(res.data.length || 0))
      .catch(() => {});
    // Fetch users (admin)
    axios
      .get('http://localhost:8082/api/users', { validateStatus: (s) => s < 500 })
      .then((res) => setUsersCount(res.data.length || 0))
      .catch(() => {});
    // Fetch metrics
    axios
      .get('http://localhost:8084/api/metrics', { validateStatus: (s) => s < 500 })
      .then((res) => setMetricsCount(res.data.length || 0))
      .catch(() => {});
  }, []);

  return (
    <Box sx={{ p: 4 }}>
      <Typography variant="h4" gutterBottom>
        Enterprise Dashboard
      </Typography>
      <Grid container spacing={2}>
        <Grid item xs={12} md={4}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Orders</Typography>
            <Typography variant="h3">{ordersCount}</Typography>
          </Paper>
        </Grid>
        <Grid item xs={12} md={4}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Users</Typography>
            <Typography variant="h3">{usersCount}</Typography>
          </Paper>
        </Grid>
        <Grid item xs={12} md={4}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6">Metrics</Typography>
            <Typography variant="h3">{metricsCount}</Typography>
          </Paper>
        </Grid>
      </Grid>
      <Box sx={{ mt: 4 }}>
        <Typography variant="h5" gutterBottom>
          Admin Module
        </Typography>
        <Suspense fallback={<div>Loading admin module...</div>}>
          <AdminApp />
        </Suspense>
      </Box>
    </Box>
  );
};

export default Dashboard;
