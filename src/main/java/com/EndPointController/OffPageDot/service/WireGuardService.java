package com.EndPointController.OffPageDot.service;
import com.EndPointController.OffPageDot.model.VPNServer;
import com.EndPointController.OffPageDot.repository.VPNServerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class WireGuardService {

        @Autowired
        private VPNServerRepository vpnServerRepository;

        public List<VPNServer> getAllServers() {
            return vpnServerRepository.findAll();
        }


}
