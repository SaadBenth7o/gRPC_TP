package app.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class ClientGrpc {
    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 9082)
                .usePlaintext()
                .build();
        
        userGrpc.userBlockingStub userStub = userGrpc.newBlockingStub(channel);
        
        LoginRequest request = LoginRequest.newBuilder()
                .setUsername("testuser")
                .setPassword("testpass")
                .build();
        
        LoginResponse response = userStub.login(request);
        
        System.out.println("Response: " + response.getMessage());
        System.out.println("Success: " + response.getSuccess());
        
        channel.shutdown();
    }
}

