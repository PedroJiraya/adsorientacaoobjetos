package repository;

import java.util.ArrayList;
import java.util.List;

public class BaseRepository<T> {
  protected List<T> itens = new ArrayList<>();

  public void adicionar(T item) {
    if (item != null) {
      itens.add(item);
    }
  }

  public List<T> listarTodos() {
    return new ArrayList<>(itens);
  }

  public boolean estaVazio() {
    return itens.isEmpty();
  }
}
