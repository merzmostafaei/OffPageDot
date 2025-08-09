package com.EndPointController.OffPageDot.model;
import jakarta.persistence.*;
import lombok.*;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class VPNConfig {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String configPath;
        private String interfaceName;

        @OneToOne
        private VPNServer server;


}
