# Simple REST API with UI

A task management REST API built with Node.js and Express, complete with a modern web interface.

## Features

- ✅ Full REST API with CRUD operations
- 🎨 Modern, responsive web UI
- 📊 Real-time task statistics
- ✨ Smooth animations and transitions
- 🎯 No external dependencies for the UI

## Installation

1. Install dependencies:
```bash
npm install
```

## Running the Application

Start the server:
```bash
npm start
```

For development with auto-reload:
```bash
npm run dev
```

The server will run on `http://localhost:3000`

## Using the Application

### Web Interface

Simply open your browser and navigate to:
```
http://localhost:3000
```

The UI provides:
- ✅ Add new tasks
- ✅ Mark tasks as complete/incomplete
- ✅ Edit existing tasks
- ✅ Delete tasks
- ✅ View task statistics (total, active, completed)
- ✅ Real-time updates

### API Endpoints (for developers)

### Get All Tasks
- **URL**: `/tasks`
- **Method**: `GET`
- **Response**: List of all tasks

```bash
curl http://localhost:3000/tasks
```

### API Documentation
Visit `/api` endpoint for API documentation:
```
http://localhost:3000/api
```

### Get Single Task
- **URL**: `/tasks/:id`
- **Method**: `GET`
- **Response**: Single task object

```bash
curl http://localhost:3000/tasks/1
```

### Create New Task
- **URL**: `/tasks`
- **Method**: `POST`
- **Body**: 
  ```json
  {
    "title": "Task title",
    "completed": false
  }
  ```

```bash
curl -X POST http://localhost:3000/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"New task","completed":false}'
```

### Update Task
- **URL**: `/tasks/:id`
- **Method**: `PUT`
- **Body**: 
  ```json
  {
    "title": "Updated title",
    "completed": true
  }
  ```

```bash
curl -X PUT http://localhost:3000/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Updated task","completed":true}'
```

### Delete Task
- **URL**: `/tasks/:id`
- **Method**: `DELETE`

```bash
curl -X DELETE http://localhost:3000/tasks/1
```

## Testing

You can test the API using:
- cURL commands (shown above)
- Postman
- Your browser (for GET requests)
- Any HTTP client

## Features

- ✅ Create tasks (POST)
- ✅ Read all tasks (GET)
- ✅ Read single task (GET)
- ✅ Update tasks (PUT)
- ✅ Delete tasks (DELETE)
- ✅ Input validation
- ✅ Error handling
- ✅ JSON responses

## Notes

This is a simple in-memory API. Data is not persisted and will be lost when the server restarts. For production use, you would want to add a database like MongoDB, PostgreSQL, or MySQL.
