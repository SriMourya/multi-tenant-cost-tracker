package com.srimourya.costtracker.model;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"team_id", "date"}
        )
)
public class CostRecord {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    @JoinColumn(name="team_id",nullable = false)
    private Team team;


    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private BigDecimal costAmount;

    public CostRecord(){

    }

    public CostRecord(Team team,LocalDate date,BigDecimal costAmount){
        this.team=team;
        this.date=date;
        this.costAmount=costAmount;
    }

    public UUID getId() {
        return id;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getCostAmount() {
        return costAmount;
    }

    public void setCostAmount(BigDecimal costAmount) {
        this.costAmount = costAmount;
    }
}
