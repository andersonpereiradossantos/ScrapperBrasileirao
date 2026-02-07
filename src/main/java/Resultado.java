
public class Resultado {
	public Equipe casa;
	public Equipe visitante;
	public int golCasa;
	public int golVisitante;
	
	public Resultado(Equipe casa, Equipe visitante, int golCasa, int golVisitante) {
		this.casa = casa;
		this.visitante = visitante;
		this.golCasa = golCasa;
		this.golVisitante = golVisitante;
	}
	
	public Equipe getCasa() {
		return casa;
	}
	public void setCasa(Equipe casa) {
		this.casa = casa;
	}
	public Equipe getVisitante() {
		return visitante;
	}
	public void setVisitante(Equipe visitante) {
		this.visitante = visitante;
	}
	public int getGolCasa() {
		return golCasa;
	}
	public void setGolCasa(int golCasa) {
		this.golCasa = golCasa;
	}
	public int getGolVisitante() {
		return golVisitante;
	}
	public void setGolVisitante(int golVisitante) {
		this.golVisitante = golVisitante;
	}	
}
