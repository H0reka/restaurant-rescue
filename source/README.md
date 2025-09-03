# Restaurant Rescue - COO-as-a-Service Landing Page

## Project Overview

Restaurant Rescue is a comprehensive web application showcasing a COO-as-a-Service business model for restaurant owners. This project includes both a professional presentation and a deployable web application with a Spring Boot backend and integrated frontend.

## Business Model

**Restaurant Rescue** offers COO-as-a-Service where:
- **Restaurant owners bring**: Investment, Setup, Brand, Sales & Marketing
- **Restaurant Rescue manages**: Operations, People, Systems

### Revenue Model
- Fixed charges covering all monthly expenses (transparent)
- Commission structure (slab-based):
  - 5% on first ₹3L revenue
  - 2% on next ₹7L revenue
  - 1% on revenue till ₹1Cr
  - 0.5% on revenue above ₹1Cr

## Project Structure

```
restaurant-rescue-backend/
├── src/main/java/com/restaurantrescue/
│   ├── RestaurantRescueApplication.java    # Main Spring Boot application
│   ├── controller/
│   │   └── RestaurantRescueController.java # REST API endpoints
│   ├── model/
│   │   └── ContactRequest.java             # Contact form model
│   ├── service/
│   │   └── ContactService.java             # Business logic service
│   └── config/
│       └── WebConfig.java                  # CORS and web configuration
├── src/main/resources/
│   ├── static/
│   │   └── index.html                      # Frontend landing page
│   └── application.properties              # App configuration
├── pom.xml                                 # Maven build configuration
└── README.md                               # This file
```

## Features

### Frontend Landing Page
- **Hero Section**: Compelling headline and call-to-action
- **Pain Points**: Why 80% of restaurants fail
- **Solution**: Division of labor explanation
- **Pricing Calculator**: Interactive commission calculator
- **Contact Form**: Lead generation with backend integration
- **Responsive Design**: Works on all devices
- **Professional Design**: Restaurant industry-focused styling

### Backend API
- **Contact Submission**: `/api/contact` - Handle contact form submissions
- **Pricing Calculator**: `/api/pricing/calculate` - Calculate commission based on revenue
- **Health Check**: `/api/health` - Application health status
- **CORS Enabled**: Cross-origin requests supported
- **Validation**: Input validation and error handling
- **Logging**: Comprehensive request/response logging

## How to Run the Application

### Prerequisites
- Java 11 or higher
- Maven 3.6+ (for building from source)
- Internet connection (for downloading dependencies)

### Option 1: Run the Pre-built JAR File

1. **Download the JAR file** (restaurant-rescue.jar)
2. **Open terminal/command prompt**
3. **Navigate to the JAR file directory**
4. **Run the application**:
   ```bash
   java -jar restaurant-rescue.jar
   ```

### Option 2: Build and Run from Source

1. **Clone/Download the source code**
2. **Navigate to the project directory**:
   ```bash
   cd restaurant-rescue-backend
   ```
3. **Build the project**:
   ```bash
   mvn clean package
   ```
4. **Run the generated JAR**:
   ```bash
   java -jar target/restaurant-rescue.jar
   ```

### Accessing the Application

Once started, the application will be available at:
- **Website**: http://localhost:8080
- **API Health Check**: http://localhost:8080/api/health
- **API Base URL**: http://localhost:8080/api

The application will automatically:
- Start the embedded Tomcat server
- Serve the static frontend files
- Enable all REST API endpoints
- Configure CORS for cross-origin requests

### Configuration Options

You can customize the application by setting environment variables or JVM properties:

```bash
# Custom port
java -Dserver.port=9090 -jar restaurant-rescue.jar

# Custom profile
java -Dspring.profiles.active=production -jar restaurant-rescue.jar

# Custom logging level
java -Dlogging.level.com.restaurantrescue=DEBUG -jar restaurant-rescue.jar
```

## API Documentation

### Contact Submission
**POST** `/api/contact`
```json
{
  "name": "John Doe",
  "phone": "+91-9999999999",
  "email": "john@example.com",
  "restaurantName": "Spice Junction",
  "currentRevenue": "3L-10L",
  "message": "Looking to scale operations"
}
```

### Pricing Calculator
**GET** `/api/pricing/calculate?revenue=3000000`
```json
{
  "success": true,
  "revenue": 3000000.0,
  "commission": 49000.0,
  "effectiveRate": 1.63,
  "breakdown": {
    "tier1": {"range": "First ₹3L", "rate": "5%", "amount": 300000.0, "commission": 15000.0},
    "tier2": {"range": "Next ₹7L", "rate": "2%", "amount": 700000.0, "commission": 14000.0},
    "tier3": {"range": "Till ₹1Cr", "rate": "1%", "amount": 2000000.0, "commission": 20000.0}
  }
}
```

### Health Check
**GET** `/api/health`
```json
{
  "status": "UP",
  "service": "Restaurant Rescue API",
  "timestamp": 1703123456789,
  "totalContacts": 5
}
```

## Deployment Options

### Local Development
- Run on `localhost:8080`
- Use for development and testing
- Access via web browser

### Production Deployment

#### Option 1: VPS/Cloud Server
1. Upload JAR file to server
2. Install Java 11+
3. Run: `nohup java -jar restaurant-rescue.jar &`
4. Configure reverse proxy (nginx/Apache) if needed
5. Set up SSL certificate for HTTPS

#### Option 2: Docker Container
```dockerfile
FROM openjdk:11-jre-slim
COPY restaurant-rescue.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

#### Option 3: Cloud Platforms
- **Heroku**: Deploy JAR directly
- **AWS**: Use Elastic Beanstalk or EC2
- **Google Cloud**: Use App Engine or Compute Engine
- **Azure**: Use App Service

### Environment Variables for Production
```bash
export SPRING_PROFILES_ACTIVE=production
export SERVER_PORT=8080
export LOGGING_LEVEL_ROOT=WARN
```

## Customization

### Frontend Customization
- Edit `src/main/resources/static/index.html`
- Modify colors, fonts, and layout
- Add new sections or features
- Update business information

### Backend Customization
- Add new API endpoints in `RestaurantRescueController`
- Implement database persistence
- Add email notification services
- Integrate with CRM systems
- Add authentication/authorization

### Configuration Customization
- Modify `application.properties`
- Add database configurations
- Configure external services
- Set up monitoring and metrics

## Business Model Integration

The application demonstrates the Restaurant Rescue business model through:

1. **Pain Point Identification**: Highlights common restaurant challenges
2. **Solution Presentation**: Clear division of responsibilities
3. **Transparent Pricing**: Interactive calculator with slab-based commission
4. **Lead Generation**: Contact form for interested restaurant owners
5. **Professional Presentation**: Industry-focused design and messaging

## Support and Maintenance

### Monitoring
- Application logs: `tail -f logs/spring.log`
- Health endpoint: `/api/health`
- JVM metrics available via actuator endpoints

### Common Issues
- **Port conflicts**: Change port using `-Dserver.port=XXXX`
- **Memory issues**: Increase heap size with `-Xmx512m`
- **CORS errors**: Check WebConfig.java for allowed origins

### Updates
- Replace JAR file with new version
- Restart the application
- Database migrations (if added) should be handled automatically

## License

This project is proprietary software for Restaurant Rescue business model demonstration.

## Contact

For technical support or business inquiries:
- Email: info@restaurantrescue.com
- Phone: +91-XXXX-XXXXX
- Website: https://www.restaurantrescue.com

---

**Restaurant Rescue**: Transform your restaurant into a scalable brand without quitting your day job!
