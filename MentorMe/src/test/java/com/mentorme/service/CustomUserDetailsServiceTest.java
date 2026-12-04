package com.mentorme.service;

import com.mentorme.model.UserAccount;
import com.mentorme.repository.UserAccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomUserDetailsServiceTest {
    private final UserAccountRepository users = mock(UserAccountRepository.class);
    private final CustomUserDetailsService service = new CustomUserDetailsService(users);

    @Test
    void trimsAndNormalizesEmailBeforeLookup() {
        UserAccount account = account("dahnialtahir97@gmail.com", "ADMIN");
        when(users.findByEmailIgnoreCase("dahnialtahir97@gmail.com")).thenReturn(Optional.of(account));
        UserDetails details = service.loadUserByUsername("  Dahnialtahir97@GMAIL.com  ");
        assertEquals("dahnialtahir97@gmail.com", details.getUsername());
        assertTrue(details.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
        verify(users).findByEmailIgnoreCase("dahnialtahir97@gmail.com");
    }

    @Test
    void normalizesRoleToSpringAuthority() {
        when(users.findByEmailIgnoreCase("student@example.com"))
                .thenReturn(Optional.of(account("student@example.com", "student")));
        UserDetails details = service.loadUserByUsername("student@example.com");
        assertTrue(details.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_STUDENT")));
    }

    @Test
    void rejectsBlankEmail() {
        assertThrows(UsernameNotFoundException.class, () -> service.loadUserByUsername("   "));
        verifyNoInteractions(users);
    }

    private UserAccount account(String email, String role) {
        UserAccount account = new UserAccount();
        account.setEmail(email);
        account.setPassword("$2a$12$test-hash");
        account.setRole(role);
        return account;
    }
}
