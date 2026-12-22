package com.github.bgizdov.multimodule.resources;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
class UserResourceTest {

  @Test
  void getUserByIdTest() {
    given()
        .accept("application/json")
        .header("Content-type", "application/json")
        .get("/users/1")
        .then()
        .log()
        .body()
        .statusCode(200)
        .assertThat()
        .contentType("application/json")
        .body("id", is(1))
        .body("userName", is("alices"))
        .body("firstName", is("Alice"))
        .body("lastName", is("Smith"));
  }

  @Test
  void getUnknownUserReturnsNotFoundTest() {
    given()
        .accept("application/json")
        .get("/users/99")
        .then()
        .statusCode(404)
        .contentType("application/json")
        .body("error.status", is(404))
        .body("error.code", is("user_not_found"))
        .body("error.message", is("User not found with ID: 99"));
  }
}
