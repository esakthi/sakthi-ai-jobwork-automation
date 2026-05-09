package com.sakthi.jobwork.security;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@Getter
public class UserPrincipal extends UsernamePasswordAuthenticationToken {
    private final Long organizationId;

    public UserPrincipal(Object principal, Object credentials, Collection<? extends GrantedAuthority> authorities, Long organizationId) {
        super(principal, credentials, authorities);
        this.organizationId = organizationId;
    }
}
