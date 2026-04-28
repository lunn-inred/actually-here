package com.actuallyhere.api.repositories;

import org.springframework.stereotype.Repository;

@Repository
public class EchoRepository {
    public String getEcho() {
        return "Echo from repository";
    }
}
