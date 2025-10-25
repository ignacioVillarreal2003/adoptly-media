package iv.adoptlymedia.application.exceptions.notFound;

public class RoleNotFoundException extends NotFoundException {
    public RoleNotFoundException() {
        super(
                "ROLE_NOT_FOUND",
                "Role not found."
        );
    }
}