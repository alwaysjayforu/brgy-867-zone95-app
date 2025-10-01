package com.your.brgyapp.data.api

object ApiConfig {
    // Change this to your deployed backend URL
    const val BASE_URL = "https://brgy-forevermore-api.herokuapp.com/api"
    
    // Local development URL (for testing)
    const val LOCAL_BASE_URL = "http://10.0.2.2:3000/api"
    
    // Use this to switch between local and production
    const val CURRENT_BASE_URL = BASE_URL
}



