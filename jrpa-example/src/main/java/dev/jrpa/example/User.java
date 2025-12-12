package dev.jrpa.example;

import dev.jrpa.JrpaEntity;

@JrpaEntity
public record User(@JrpaEntity.Id long id, String username, String password) {

}
