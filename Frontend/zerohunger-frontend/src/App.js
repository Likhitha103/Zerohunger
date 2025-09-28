import React, { useState, useEffect } from 'react';
import axios from 'axios'; // Import axios
import './App.css';

function App() {
  // 'useState' creates a state variable to hold our array of donations
  const [donations, setDonations] = useState([]);

  // 'useEffect' runs a function once when the component loads.
  // The empty array [] at the end means "only run this one time".
  useEffect(() => {
    // We use axios to make a GET request to our backend API
    axios.get('/api/donations')
      .then(response => {
        // If the request is successful, update our state with the data
        setDonations(response.data);
      })
      .catch(error => {
        // If there's an error, log it to the console
        console.error('There was an error fetching the donations!', error);
      });
  }, []);

  return (
    <div className="App">
      <header className="App-header">
        <h1>Zero Hunger Donations</h1>
        <div className="donation-list">
          <h2>Available Donations</h2>
          {/* We check if there are any donations. If not, we show a message. */}
          {donations.length === 0 ? (
            <p>No donations found. Add one to the database!</p>
          ) : (
            <ul>
              {/* We use .map() to loop over the donations array and create a list item for each one */}
              {donations.map(donation => (
                <li key={donation.id}>
                  <strong>{donation.donorName}</strong> donated {donation.quantity} units of <strong>{donation.foodType}</strong>.
                </li>
              ))}
            </ul>
          )}
        </div>
      </header>
    </div>
  );
}

export default App;