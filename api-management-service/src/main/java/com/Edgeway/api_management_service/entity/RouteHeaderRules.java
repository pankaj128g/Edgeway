package com.Edgeway.api_management_service.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;


@Entity
@Table(name = "route_header_rules")
@Getter
@Setter
@NoArgsConstructor
public class RouteHeaderRules {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_pk", nullable = false)
    private ApiRoute route;

    private String direction;

    private String action;

    private String headerName;

    private String headerValue;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
