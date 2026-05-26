package com.railway.model;

import java.sql.Timestamp;

public class User {

    private int       userId;
    private String    username;
    private String    password;
    private String    fullName;
    private String    email;
    private String    phone;
    private String    role;    
    private boolean   isActive;
    private Timestamp createdAt;
    public User() {}
    public User(String username, String password, String fullName,
                String email, String phone, String role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email    = email;
        this.phone    = phone;
        this.role     = role;
        this.isActive = true;
    }
    public int       getUserId()    { return userId;    }
    public String    getUsername()  { return username;  }
    public String    getPassword()  { return password;  }
    public String    getFullName()  { return fullName;  }
    public String    getEmail()     { return email;     }
    public String    getPhone()     { return phone;     }
    public String    getRole()      { return role;      }
    public boolean   isActive()     { return isActive;  }
    public Timestamp getCreatedAt() { return createdAt; }

    public void setUserId(int userId)          { this.userId   = userId;   }
    public void setUsername(String username)   { this.username = username; }
    public void setPassword(String password)   { this.password = password; }
    public void setFullName(String fullName)   { this.fullName = fullName; }
    public void setEmail(String email)         { this.email    = email;    }
    public void setPhone(String phone)         { this.phone    = phone;    }
    public void setRole(String role)           { this.role     = role;     }
    public void setActive(boolean active)      { this.isActive = active;   }
    public void setCreatedAt(Timestamp ts)     { this.createdAt= ts;       }

    public boolean isAdmin() { return "ADMIN".equalsIgnoreCase(role); }

    @Override
    public String toString() {
        return "User{id=" + userId + ", username='" + username + "', role='" + role + "'}";
    }
}