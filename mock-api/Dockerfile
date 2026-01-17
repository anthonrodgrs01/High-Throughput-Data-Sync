FROM node:18

WORKDIR /app

# 1. Copy package files and install dependencies
COPY package*.json ./
RUN npm install

# 2. Explicitly copy server.js
# If this line fails, it means Docker cannot see server.js in the mock-api folder
COPY server.js ./

EXPOSE 3000

CMD ["node", "server.js"]