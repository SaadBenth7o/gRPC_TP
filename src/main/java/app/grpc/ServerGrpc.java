package app.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;

import java.io.IOException;

public class ServerGrpc {
    private Server server;

    private void start() throws IOException {
        int port = 9082;
        server = ServerBuilder.forPort(port)
                .addService(new UserServiceImpl())
                .build()
                .start();
        System.out.println("Server started, listening on " + port);
        
        Runtime.getRuntime().addShutdownHook(new Thread() {
            @Override
            public void run() {
                System.err.println("*** shutting down gRPC server since JVM is shutting down");
                ServerGrpc.this.stop();
                System.err.println("*** server shut down");
            }
        });
    }

    private void stop() {
        if (server != null) {
            server.shutdown();
        }
    }

    private void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        final ServerGrpc server = new ServerGrpc();
        server.start();
        server.blockUntilShutdown();
    }

    static class UserServiceImpl extends userGrpc.userImplBase {
        @Override
        public void login(LoginRequest req, StreamObserver<LoginResponse> responseObserver) {
            String username = req.getUsername();
            String password = req.getPassword();
            
            LoginResponse reply = LoginResponse.newBuilder()
                    .setMessage("Login attempt for user: " + username)
                    .setSuccess(true)
                    .build();
            
            responseObserver.onNext(reply);
            responseObserver.onCompleted();
        }
    }
}

