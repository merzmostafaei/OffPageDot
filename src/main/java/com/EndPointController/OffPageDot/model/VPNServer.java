package com.EndPointController.OffPageDot.model;

import jakarta.persistence.*;
import lombok.*;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class VPNServer {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;
        private String location;
        private String status;

        @OneToOne(mappedBy = "server", cascade = CascadeType.ALL)
        private VPNConfig config;


}
