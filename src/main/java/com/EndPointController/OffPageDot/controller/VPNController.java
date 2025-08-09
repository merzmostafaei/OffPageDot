package com.EndPointController.OffPageDot.controller;

import com.EndPointController.OffPageDot.model.VPNServer;
import com.EndPointController.OffPageDot.service.DockerService;
import com.EndPointController.OffPageDot.service.WireGuardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vpn")
public class VPNController {

    @Autowired
    private WireGuardService wireGuardService;

    @Autowired
    private DockerService dockerService;

    @PostMapping("/start/{serverId}")
    public String startVPN(@PathVariable Long serverId) {
        return dockerService.startContainer(serverId);
    }

    @PostMapping("/stop/{serverId}")
    public String stopVPN(@PathVariable Long serverId) {
        return dockerService.stopContainer(serverId);
    }

    @GetMapping("/servers")
    public List<VPNServer> listServers() {
        return wireGuardService.getAllServers();
    }
}
