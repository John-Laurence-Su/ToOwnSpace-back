# Railway deployment

1. Create a Railway project and add a MySQL service.
2. Deploy this repository as a separate service. Railway detects the `Dockerfile` and builds the Java 17 application. The container activates the `railway` Spring profile and limits JVM memory for small Railway instances.
3. In the application service variables, reference the MySQL service's connection values:

   ```text
   MYSQLHOST=${{MySQL.MYSQLHOST}}
   MYSQLPORT=${{MySQL.MYSQLPORT}}
   MYSQLDATABASE=${{MySQL.MYSQLDATABASE}}
   MYSQLUSER=${{MySQL.MYSQLUSER}}
   MYSQLPASSWORD=${{MySQL.MYSQLPASSWORD}}
   ```

   Replace `MySQL` with the exact name of the database service in Railway.
4. Railway supplies `PORT`; the application listens on that port automatically. No public port or local database URL needs to be configured manually. The domain root (`/`) and `/health` return a small status response and can be used as HTTP checks.

The Railway profile requires the MySQL variables above and will not fall back to a local database. If any are missing, check the app service's variable references. The MySQL credentials are read from environment variables; do not commit production credentials to `application.properties`.