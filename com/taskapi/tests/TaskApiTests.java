package com.taskapi.tests;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@DisplayName("Task Management API Tests")
public class TaskApiTests extends BaseTest {

    @Test
    @DisplayName("GET /api - Should return API documentation")
    public void testGetApiDocumentation() {
        given()
                .contentType("application/json")
                .when()
                .get("/api")
                .then()
                .statusCode(200)
                .body("message", equalTo("Welcome to the Task Management API"))
                .body("endpoints", notNullValue());
    }

    @Test
    @DisplayName("GET /tasks - Should return all tasks")
    public void testGetAllTasks() {
        given()
                .contentType("application/json")
                .when()
                .get(TASKS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("count", greaterThanOrEqualTo(0))
                .body("data", notNullValue());
    }

    @Test
    @DisplayName("GET /tasks/:id - Should return a single task")
    public void testGetSingleTask() {
        given()
                .contentType("application/json")
                .when()
                .get(TASKS_ENDPOINT + "/1")
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("data.id", equalTo(1))
                .body("data.title", notNullValue());
    }

    @Test
    @DisplayName("GET /tasks/:id - Should return 404 for non-existent task")
    public void testGetNonExistentTask() {
        given()
                .contentType("application/json")
                .when()
                .get(TASKS_ENDPOINT + "/99999")
                .then()
                .statusCode(404)
                .body("success", equalTo(false))
                .body("message", equalTo("Task not found"));
    }

    @Test
    @DisplayName("POST /tasks - Should create a new task")
    public void testCreateTask() {
        String taskBody = "{ \"title\": \"Test Task17\", \"completed\": false }";

        given()
                .contentType("application/json")
                .body(taskBody)
                .when()
                .post(TASKS_ENDPOINT)
                .then()
                .statusCode(201)
                .body("success", equalTo(true))
                .body("message", equalTo("Task created successfully"))
                .body("data.title", equalTo("Test Task"))
                .body("data.completed", equalTo(false))
                .body("data.id", notNullValue());
    }

    @Test
    @DisplayName("POST /tasks - Should fail without title")
    public void testCreateTaskWithoutTitle() {
        String taskBody = "{ \"completed\": false }";

        given()
                .contentType("application/json")
                .body(taskBody)
                .when()
                .post(TASKS_ENDPOINT)
                .then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body("message", equalTo("Title is required"));
    }

    @Test
    @DisplayName("PUT /tasks/:id - Should update task")
    public void testUpdateTask() {
        String updateBody = "{ \"title\": \"Updated Task\", \"completed\": true }";

        given()
                .contentType("application/json")
                .body(updateBody)
                .when()
                .put(TASKS_ENDPOINT + "/1")
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("message", equalTo("Task updated successfully"))
                .body("data.title", equalTo("Updated Task"))
                .body("data.completed", equalTo(true));
    }

    @Test
    @DisplayName("PUT /tasks/:id - Should return 404 for non-existent task")
    public void testUpdateNonExistentTask() {
        String updateBody = "{ \"title\": \"Updated\" }";

        given()
                .contentType("application/json")
                .body(updateBody)
                .when()
                .put(TASKS_ENDPOINT + "/99999")
                .then()
                .statusCode(404)
                .body("success", equalTo(false))
                .body("message", equalTo("Task not found"));
    }

    @Test
    @DisplayName("DELETE /tasks/:id - Should delete a task")
    public void testDeleteTask() {
        // First create a task
        Response createResponse = given()
                .contentType("application/json")
                .body("{ \"title\": \"Task to Delete\" }")
                .when()
                .post(TASKS_ENDPOINT);

        int taskId = createResponse.jsonPath().getInt("data.id");

        // Then delete it
        given()
                .contentType("application/json")
                .when()
                .delete(TASKS_ENDPOINT + "/" + taskId)
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("message", equalTo("Task deleted successfully"));
    }

    @Test
    @DisplayName("DELETE /tasks/:id - Should return 404 for non-existent task")
    public void testDeleteNonExistentTask() {
        given()
                .contentType("application/json")
                .when()
                .delete(TASKS_ENDPOINT + "/99999")
                .then()
                .statusCode(404)
                .body("success", equalTo(false))
                .body("message", equalTo("Task not found"));
    }

    @Test
    @DisplayName("End-to-end workflow - Create, Read, Update, Delete")
    public void testCompleteWorkflow() {
        // Create
        Response createResponse = given()
                .contentType("application/json")
                .body("{ \"title\": \"E2E Test Task\", \"completed\": false }")
                .when()
                .post(TASKS_ENDPOINT);

        int taskId = createResponse.jsonPath().getInt("data.id");

        // Read
        given()
                .contentType("application/json")
                .when()
                .get(TASKS_ENDPOINT + "/" + taskId)
                .then()
                .statusCode(200)
                .body("data.title", equalTo("E2E Test Task"));

        // Update
        given()
                .contentType("application/json")
                .body("{ \"title\": \"Updated E2E Task\", \"completed\": true }")
                .when()
                .put(TASKS_ENDPOINT + "/" + taskId)
                .then()
                .statusCode(200)
                .body("data.completed", equalTo(true));

        // Delete
        given()
                .contentType("application/json")
                .when()
                .delete(TASKS_ENDPOINT + "/" + taskId)
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }
}