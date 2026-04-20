const http = require('http');

const loginData = JSON.stringify({
    email: 'admin@inventory.com',
    password: 'admin123'
});

const req = http.request({
    hostname: 'localhost',
    port: 8080,
    path: '/api/auth/login',
    method: 'POST',
    headers: {
        'Content-Type': 'application/json',
        'Content-Length': Buffer.byteLength(loginData)
    }
}, (res) => {
    let data = '';
    res.on('data', (chunk) => data += chunk);
    res.on('end', () => {
        const token = JSON.parse(data).accessToken;
        
        // 1. Create a Product
        const productData = JSON.stringify({
            name: 'Demo System Laptop',
            sku: 'CS-DEMO-001',
            price: 1500.0,
            quantity: 20,
            category: 'Electronics',
            minStockLevel: 5
        });
        
        const reqProd = http.request({
            hostname: 'localhost',
            port: 8080,
            path: '/api/products',
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`,
                'Content-Length': Buffer.byteLength(productData)
            }
        });
        reqProd.write(productData);
        reqProd.end();

        // 2. Create an Inquiry
        const inquiryData = JSON.stringify({
            customerName: 'Virtual Agent',
            customerEmail: 'agent@system.com',
            customerPhone: '555-1234',
            message: 'Need a demo quote generated.'
        });
        
        const reqInq = http.request({
            hostname: 'localhost',
            port: 8080,
            path: '/api/inquiries',
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': `Bearer ${token}`,
                'Content-Length': Buffer.byteLength(inquiryData)
            }
        });
        reqInq.write(inquiryData);
        reqInq.end();
        console.log("Success! Items injected through the backend API.");
    });
});

req.write(loginData);
req.end();
