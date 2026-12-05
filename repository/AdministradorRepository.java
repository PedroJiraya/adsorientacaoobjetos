package repository;

import model.Administrador;

public class AdministradorRepository extends BaseRepository<Administrador> {

  public Administrador buscarPorLogin(String login) {
    if (login == null) {
      return null;
    }
    for (Administrador admin : itens) {
      if (admin.getLogin().equalsIgnoreCase(login.trim())) {
        return admin;
      }
    }
    return null;
  }
}
