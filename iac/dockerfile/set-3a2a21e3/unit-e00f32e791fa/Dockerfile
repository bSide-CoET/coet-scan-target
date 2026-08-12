FROM node:20-slim

WORKDIR /app

COPY package*.json ./
RUN npm ci --omit=dev
COPY . .

# No USER instruction is set, so the process runs as root (uid 0) inside
# the container. A remote code execution or dependency-confusion bug in
# this app would give the attacker root inside the container and a much
# easier path to escaping to the host.
EXPOSE 3000
CMD ["node", "server.js"]
