package utils;

public class PermissionChecker {

    public static boolean isAdmin(){
        return Session.getCurrentUser() != null &&
                Session.getCurrentUser().getRole() == UserRole.ADMIN;
    }

    public static boolean isGuru(){
        return Session.getCurrentUser() != null &&
                Session.getCurrentUser().getRole() == UserRole.GURU;
    }

    public static boolean isSiswa(){
        return Session.getCurrentUser() != null &&
                Session.getCurrentUser().getRole() == UserRole.SISWA;
    }

}