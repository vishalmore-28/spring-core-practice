package com.NIT.LabTask14.controller;

import com.NIT.LabTask14.service.HospitalRoom;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Demonstrates @Primary default injection alongside @Qualifier overrides for hospital rooms.
 */
@Service("roomAllocationService")
public class RoomAllocationService {

    private final HospitalRoom defaultRoom;
    private final HospitalRoom icuRoom;
    private final HospitalRoom privateRoom;

    @Autowired
    public RoomAllocationService(
            HospitalRoom defaultRoom,
            @Qualifier("icuRoom") HospitalRoom icuRoom,
            @Qualifier("privateRoom") HospitalRoom privateRoom) {
        this.defaultRoom = defaultRoom;
        this.icuRoom = icuRoom;
        this.privateRoom = privateRoom;
    }

    public List<String> allocateAllRoomTypes() {
        return List.of(
                "Default (@Primary) -> " + defaultRoom.allocateRoom(),
                "ICU (@Qualifier) -> " + icuRoom.allocateRoom(),
                "Private (@Qualifier) -> " + privateRoom.allocateRoom()
        );
    }
}
