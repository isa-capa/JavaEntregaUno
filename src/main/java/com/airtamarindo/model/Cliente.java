package com.airtamarindo.model;

    public class Cliente {
        private Long id;
        private String razonSocial;
        private String rfc;
        private String email;
        private String telefono;

        public Cliente() {}

        public Cliente(Long id, String razonSocial, String rfc, String email, String telefono) {
            this.id = id;
            this.razonSocial = razonSocial;
            this.rfc = rfc;
            this.email = email;
            this.telefono = telefono;
            }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRazonSocial() { return razonSocial; }
    public void setRazonSocial(String razonSocial) { this.razonSocial = razonSocial; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    @Override
    public String toString() {
    return "Cliente{" +
    "id=" + id +
    ", razonSocial='" + razonSocial + '\'' +
    ", rfc='" + rfc + '\'' +
    ", email='" + email + '\'' +
    ", telefono='" + telefono + '\'' +
    '}';
    }
    }