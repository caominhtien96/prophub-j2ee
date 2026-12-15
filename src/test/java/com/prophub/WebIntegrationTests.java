package com.prophub;

import com.prophub.entity.Property;
import com.prophub.enums.PropertyStatus;
import com.prophub.repository.PropertyRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class WebIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PropertyRepository propertyRepository;

    @Test
    void publicPagesShouldBeAccessible() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("PropHub")));

        mockMvc.perform(get("/properties"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Tìm thấy")));

        mockMvc.perform(get("/properties").param("city", "Hà Nội").param("listingType", "SALE"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/login")).andExpect(status().isOk());
        mockMvc.perform(get("/register")).andExpect(status().isOk());
    }

    @Test
    void propertyDetailShouldRenderAndReturn404WhenMissing() throws Exception {
        Property approved = propertyRepository.findTop6ByStatusOrderByCreatedAtDesc(PropertyStatus.APPROVED).get(0);

        mockMvc.perform(get("/properties/" + approved.getId()))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString(approved.getTitle())));

        mockMvc.perform(get("/properties/999999"))
                .andExpect(status().isNotFound())
                .andExpect(view().name("error/404"));
    }

    @Test
    void anonymousUserShouldBeRedirectedFromProtectedRoutes() throws Exception {
        mockMvc.perform(get("/favorites"))
                .andExpect(status().is3xxRedirection());
        mockMvc.perform(get("/agent/properties"))
                .andExpect(status().is3xxRedirection());
        mockMvc.perform(get("/admin/dashboard"))
                .andExpect(status().is3xxRedirection());
    }

    @Test
    @WithUserDetails("user@prophub.vn")
    void regularUserAccessControl() throws Exception {
        mockMvc.perform(get("/favorites")).andExpect(status().isOk());
        mockMvc.perform(get("/appointments")).andExpect(status().isOk());
        mockMvc.perform(get("/profile")).andExpect(status().isOk());
        mockMvc.perform(get("/agent/properties")).andExpect(status().isForbidden());
        mockMvc.perform(get("/admin/dashboard")).andExpect(status().isForbidden());
    }

    @Test
    @WithUserDetails("agent@prophub.vn")
    void agentAccessControl() throws Exception {
        mockMvc.perform(get("/agent/properties")).andExpect(status().isOk());
        mockMvc.perform(get("/agent/properties/new")).andExpect(status().isOk());
        mockMvc.perform(get("/agent/appointments")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/dashboard")).andExpect(status().isForbidden());
    }

    @Test
    @WithUserDetails("admin@prophub.vn")
    void adminAccessControl() throws Exception {
        mockMvc.perform(get("/admin/dashboard")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/properties")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/users")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/categories")).andExpect(status().isOk());
        mockMvc.perform(get("/admin/reports")).andExpect(status().isOk());
    }
}
