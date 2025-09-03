# Restaurant Rescue - Deployment Guide

## Quick Start (5 Minutes)

1. **Download** the restaurant-rescue-complete.zip file
2. **Extract** the ZIP file to your desired location
3. **Double-click** run.bat (Windows) or run.sh (Mac/Linux)
4. **Open** your browser to http://localhost:8080
5. **Done!** Your Restaurant Rescue landing page is live

## Deployment Options

### Local Development/Demo
- Use the provided run scripts
- Perfect for testing and demonstrations
- Access via http://localhost:8080

### Production Hosting

#### Option 1: VPS/Cloud Server (Recommended)
1. Upload restaurant-rescue.jar to your server
2. Install Java 11+ on the server
3. Run: `java -jar restaurant-rescue.jar`
4. Configure firewall to allow port 8080
5. Set up domain name and SSL certificate
6. Optional: Use reverse proxy (nginx) for port 80/443

#### Option 2: Heroku (Free Tier Available)
1. Create Heroku account
2. Install Heroku CLI
3. Create new Heroku app
4. Deploy the JAR file
5. Your app will be available at https://your-app-name.herokuapp.com

#### Option 3: AWS/Google Cloud/Azure
- Use Elastic Beanstalk (AWS)
- Use App Engine (Google Cloud)  
- Use App Service (Azure)
- Upload the JAR file and configure auto-scaling

## File Structure After Extraction

```
restaurant-rescue/
├── restaurant-rescue.jar          # Main application JAR file
├── run.bat                       # Windows run script
├── run.sh                        # Mac/Linux run script
├── README.md                     # Detailed documentation
├── DEPLOYMENT-GUIDE.md           # This file
└── source/                       # Source code (optional)
    └── restaurant-rescue-backend/ # Complete Spring Boot project
```

## Customization

### Quick Customizations (No Coding Required)
- **Contact Information**: Update phone/email in the frontend
- **Pricing Slabs**: Modify commission rates in the calculator
- **Business Name**: Change "Restaurant Rescue" to your brand name
- **Colors/Logo**: Update CSS styles for your branding

### Advanced Customizations (Coding Required)
- **Database Integration**: Add MySQL/PostgreSQL persistence
- **Email Notifications**: Integrate with SendGrid/Mailgun
- **CRM Integration**: Connect to Salesforce/HubSpot
- **Payment Processing**: Add Stripe/Razorpay integration
- **Authentication**: Add admin dashboard with login

## Technical Requirements

### Minimum System Requirements
- **Java**: Version 11 or higher
- **RAM**: 512 MB available
- **Storage**: 100 MB free space
- **Network**: Internet connection for initial startup
- **OS**: Windows 7+, macOS 10.12+, Linux (any modern distribution)

### Recommended for Production
- **Java**: Version 17 (LTS)
- **RAM**: 2 GB available
- **Storage**: 1 GB free space
- **CPU**: 2 cores minimum
- **Network**: Stable internet connection with sufficient bandwidth

## Security Considerations

### Development/Demo Environment
- Default settings are fine
- Access via localhost only
- No external access by default

### Production Environment
- **SSL Certificate**: Always use HTTPS in production
- **Firewall**: Restrict access to necessary ports only
- **Updates**: Keep Java and server software updated
- **Backup**: Regular backups of logs and data
- **Monitoring**: Set up health checks and alerts

## Monitoring and Logs

### Application Logs
- Check console output for real-time logs
- Health check: http://localhost:8080/api/health
- Application info at startup shows configuration

### Production Monitoring
- Use external monitoring services (Pingdom, UptimeRobot)
- Set up log aggregation (ELK stack, Splunk)
- Configure alerts for downtime or errors

## Troubleshooting

### Common Issues

#### "Java not found" Error
- **Solution**: Install Java 11+ and add to system PATH
- **Download**: https://adoptopenjdk.net/

#### Port 8080 Already in Use
- **Solution**: Stop other applications using port 8080
- **Alternative**: Run with custom port: `java -Dserver.port=9090 -jar restaurant-rescue.jar`

#### Cannot Access from Other Machines
- **Solution**: Configure firewall to allow port 8080
- **Windows**: Windows Defender Firewall settings
- **Linux**: `sudo ufw allow 8080`
- **macOS**: System Preferences > Security & Privacy > Firewall

#### Slow Performance
- **Solution**: Increase Java heap size: `java -Xmx1g -jar restaurant-rescue.jar`
- **Alternative**: Use a server with more RAM

### Getting Help
- Check the logs in the console for error messages
- Verify Java version: `java -version`
- Test connectivity: http://localhost:8080/api/health
- Review the README.md for detailed documentation

## Support

For technical support:
- **Email**: tech-support@restaurantrescue.com
- **Documentation**: Check README.md for detailed instructions
- **Updates**: New versions will be provided with upgrade instructions

For business inquiries:
- **Email**: info@restaurantrescue.com
- **Phone**: +91-XXXX-XXXXX
- **Website**: https://www.restaurantrescue.com

---

**Success Guarantee**: If you can't get the application running in 15 minutes, contact our support team for free assistance!
