package com.EndPointController.OffPageDot.service;
import com.EndPointController.OffPageDot.utils.ShellUtil;
import org.springframework.stereotype.Service;

    @Service
    public class DockerService {

        public String startContainer(Long serverId) {
            String command = "docker-compose -f ./docker/wg0/docker-compose.yml up -d";
            return ShellUtil.executeCommand(command);
        }

        public String stopContainer(Long serverId) {
            String command = "docker-compose -f ./docker/wg0/docker-compose.yml down";
            return ShellUtil.executeCommand(command);
        }


}
