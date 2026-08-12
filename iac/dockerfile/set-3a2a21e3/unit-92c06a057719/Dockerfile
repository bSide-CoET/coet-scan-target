FROM node:20-slim

WORKDIR /app

COPY package*.json ./
RUN npm ci --omit=dev
COPY . .

# Create an unprivileged user/group and drop root before running the app.
RUN groupadd --gid 1001 appgroup \
    && useradd --uid 1001 --gid appgroup --shell /usr/sbin/nologin --create-home appuser \
    && chown -R appuser:appgroup /app

USER appuser

EXPOSE 3000
CMD ["node", "server.js"]
