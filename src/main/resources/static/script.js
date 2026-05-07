document.getElementById('transForm').addEventListener('submit', async (e) => {
    e.preventDefault();
    const data = {
        description: document.getElementById('desc').value,
        amount: parseFloat(document.getElementById('amount').value),
        type: document.getElementById('type').value,
        category: document.getElementById('category').value
    };
    
    console.log('Sending data:', data);
    
    try {
        const response = await fetch('/api/transactions', {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: JSON.stringify(data)
        });
        
        if (response.ok) {
            const result = await response.json();
            console.log('Saved transaction:', result);
            document.getElementById('transForm').reset();
            loadData();
        } else {
            console.error('Error saving transaction:', response.status);
        }
    } catch (error) {
        console.error('Network error:', error);
    }
});

async function loadData() {
    const res = await fetch('/api/transactions');
    const data = await res.json();
    const list = document.getElementById('transList');
    list.innerHTML = '';
    data.forEach(t => {
        const li = document.createElement('li');
        li.textContent = `${t.description} - ${t.type} - ${t.category}: ₹${t.amount} (${t.date})`;
        list.appendChild(li);
    });
}
loadData();