import { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [student, setStudent] = useState(null);

  const API_URL = `http://72.61.224.106:8080/student/${2}`; // Fetch student with ID 2

  useEffect(() => {
    fetch(API_URL)
      .then(res => {
        if (!res.ok) throw new Error('Student not found');
        return res.json();
      })
      .then(data => setStudent(data))
      .catch(err => console.error(err));
  }, []);

  console.log(student);

  return (
    <div className="App">
      <h1>Student Details</h1>
      {student ? (
        <div>
          <p><strong>ID:</strong> {student.id}</p>
          <p><strong>First Name:</strong> {student.firstName}</p>
          <p><strong>Last Name:</strong> {student.lastName}</p>
          <p><strong>Email:</strong> {student.email}</p>
          <p><strong>Course:</strong> {student.course}</p>
        </div>
      ) : (
        <p>Loading student data...</p>
      )}
    </div>
  );
}

export default App;
