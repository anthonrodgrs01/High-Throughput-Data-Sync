const express = require('express');
const app = express();
const PORT = 3000;

// Helper to generate dummy data
const generateContacts = () => {
    const contacts = [];
    for (let i = 0; i < 100; i++) {
        contacts.push({
            id: `003${Math.random().toString(36).substr(2, 15)}`, // Fake Salesforce ID
            name: `User ${Math.floor(Math.random() * 1000)}`,
            email: `user${Math.floor(Math.random() * 1000)}@example.com`,
            updated_at: new Date().toISOString()
        });
    }
    return contacts;
};

app.get('/contacts', (req, res) => {
    // 1. Simulate Latency (Sleep for 200ms)
    setTimeout(() => {
        // 2. Simulate Chaos (10% chance of 500 Error)
        if (Math.random() < 0.1) {
            console.log('💥 Simulating API Failure (500)');
            return res.status(500).json({ error: 'Internal Server Error' });
        }

        console.log('✅ Serving 100 contacts');
        res.json(generateContacts());
    }, 200);
});

app.listen(PORT, () => {
    console.log(`FakeSalesforce API running on http://localhost:${PORT}`);
});
