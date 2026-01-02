package com.srimourya.costtracker.controller;


import com.srimourya.costtracker.dto.TeamResponse;
import com.srimourya.costtracker.model.Team;
import com.srimourya.costtracker.model.Tenant;
import com.srimourya.costtracker.service.TeamService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {
    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @PostMapping
    public ResponseEntity<Team> createTeam(@RequestBody Team team){
        Team created=teamService.createTeam(team.getName());

        TeamResponse response = new TeamResponse(
                created.getId(),
                created.getTenant().getId(),
                created.getName()
        );


        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping
    public ResponseEntity<List<Team>> listTeams() {
        return ResponseEntity.ok(teamService.listTeams());
    }



}
