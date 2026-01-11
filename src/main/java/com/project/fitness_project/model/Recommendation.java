package com.project.fitness_project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Recommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id",nullable = false, foreignKey = @ForeignKey(name="fk_recommedation"))
    @JsonIgnore
    private User user;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="activity_id",nullable = false, foreignKey = @ForeignKey(name="fk_recommedation_activity"))
    @JsonIgnore
    private Activity activity;
    private String type;

    //we want more size
    @Column(length = 2000)
    private String recommendation;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String>improvemnets;
    @JdbcTypeCode(SqlTypes.JSON)

    @Column(columnDefinition = "json")
    private List<String> suggestion;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String> safety;
    @CreationTimestamp
    private LocalDateTime createAt;
    @UpdateTimestamp
    private LocalDateTime  updatedAt;


}
