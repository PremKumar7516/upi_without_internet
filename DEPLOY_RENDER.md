# Deploying the UPI Offline Mesh demo to Render

1. Push this project to GitHub.
2. In Render, choose **New + → Blueprint** (or **New + → Web Service**).
3. Connect the GitHub repository containing this project.
4. If using a Web Service, select **Docker** as the runtime and `Dockerfile` as the Dockerfile path.
5. Deploy. Render builds the Docker image and starts the Spring Boot app.
6. Open the `onrender.com` URL shown by Render. The dashboard is served at `/`.

## Demo data warning

This project uses an in-memory H2 database (`jdbc:h2:mem:upimesh`). Data is temporary and resets when the process restarts or the instance sleeps/redeploys. This deployment is suitable for a portfolio/demo, not real payments or production use.

## Important limitations

The project README describes a simulated mesh network and virtual devices. It does not connect to actual Bluetooth devices, banks, NPCI, or live UPI rails. Present it as an offline-payment **simulation/prototype**, not a real payment service.
