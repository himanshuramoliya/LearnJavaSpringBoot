package com.learn.security.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learn.security.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration test for UserController
 * 
 * C# Equivalent:
 * [Fact]
 * public async Task CreateUser_ReturnsOk_WhenValid() {
 *     // Arrange
 *     var client = _factory.CreateClient();
 *     var user = new User { Username = "test", Email = "test@example.com" };
 *     
 *     // Act
 *     var response = await client.PostAsJsonAsync("/api/users", user);
 *     
 *     // Assert
 *     response.EnsureSuccessStatusCode();
 * }
 */
@WebMvcTest(UserController.class)  // C#: WebApplicationFactory<Program>
class UserControllerTest {
    
    @Autowired
    private MockMvc mockMvc;  // C#: HttpClient or WebApplicationFactory
    
    @Autowired
    private ObjectMapper objectMapper;  // C#: JsonSerializer
    
    @Test
    @WithMockUser  // C#: [Authorize] or configure test authentication
    void getCurrentUser_ReturnsOk_WhenAuthenticated() throws Exception {
        mockMvc.perform(get("/api/users/me"))  // C#: await client.GetAsync("/api/users/me")
            .andExpect(status().isOk())  // C#: response.EnsureSuccessStatusCode()
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Current user")));
    }
    
    @Test
    void createUser_ReturnsOk_WhenValid() throws Exception {
        User user = new User("testuser", "test@example.com", "password123");
        
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)  // C#: ContentType = "application/json"
                .content(objectMapper.writeValueAsString(user)))  // C#: JsonContent.Create(user)
            .andExpect(status().isOk());
    }
    
    @Test
    void createUser_ReturnsBadRequest_WhenInvalid() throws Exception {
        User user = new User("", "invalid-email", "123");  // Invalid data
        
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(user)))
            .andExpect(status().isBadRequest());  // C#: Assert.Equal(HttpStatusCode.BadRequest, response.StatusCode)
    }
}

