import { useState } from 'react'
import axios from 'axios';
import soleraLogo from './assets/solera.jpg';
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'

function App() {
  const [count, setCount] = useState(0)
  const[name,setName] = useState('');
  const[age,setAge] = useState('');
  const[users,setUsers] = useState([]);
  const handleSendUser = async()=>{
    try{
      await axios.post('http://localhost:8080/users/user',{
        name,
        age
      });
      alert("User sent")
      setAge('');
      setName('');
    }catch(error){
      alert("Error sending user info");
    }
  };
  const handleGetUsers = async()=>{
    try{
      const response = await axios.get('http://localhost:8080/users/all');
      setUsers(response.data);
    }catch(error){
      alert("Error retrieven users");
    }
  };


  return (
    <>
      <div>
        <img src= {soleraLogo}></img>
        <h2>Solera HPELS Management</h2>
        <input type="text" placeholder='User name' value={name} onChange={e=>setName(e.target.value)}></input>
        <input type="number" placeholder='Age' value={age} onChange={e=>setAge(e.target.value)}></input>
        <br></br>
        <button onClick={handleSendUser}>Send user info</button>
        <br></br>
        <button onClick={handleGetUsers}>Get all user info</button>
        <ul>
          {users.map(user =>(
            <li key={user.id}>Name: {user.name} -  Age: {user.age}</li>
          ))}
        </ul>
      </div>
    </>
  )
}

export default App
