package com.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MovieApiTest {
    @Autowired MockMvc http;
    @Autowired ObjectMapper mapper;
    final String url = "/api/movies";

    @Test void lifecycle() throws Exception {
        String item = "{\"title\":\"Snow\",\"genre\":\"Drama\"}";
        String body = http.perform(post(url).contentType("application/json").content(item))
            .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long id = mapper.readTree(body).get("id").asLong();
        String path = url + "/" + id;
        http.perform(get(path)).andExpect(jsonPath("$.title").value("Snow"));
        http.perform(put(path).contentType("application/json").content(item.replace("Snow","Rain")))
            .andExpect(status().isOk()).andExpect(jsonPath("$.title").value("Rain"));
        http.perform(post(url).contentType("application/json").content("{\"id\":" + id + "," + item.substring(1)))
            .andExpect(status().isCreated());
        http.perform(get(path)).andExpect(jsonPath("$.title").value("Rain"));
        http.perform(delete(path)).andExpect(status().isNoContent());
        http.perform(get(path)).andExpect(status().isNotFound());
    }

    @Test void invalidInput() throws Exception {
        http.perform(post(url).contentType("application/json").content("{}")).andExpect(status().isBadRequest());
        http.perform(delete(url+"/99999")).andExpect(status().isNotFound());
    }
}
