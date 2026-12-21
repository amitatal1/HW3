package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coefficients;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[1];
		coefficients[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int degree = 0;
		for (int i = 0; i < coefficients.length; i++) {
			if (coefficients[i] != 0.0) {
				degree = i;
			}
		}
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < coefficients.length) {
			return coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (c == 0.0 && n >= coefficients.length) {
			return;
		}
		if (n >= coefficients.length) {
			double[] newCoefficients = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				newCoefficients[i] = coefficients[i];
			}
			coefficients = newCoefficients;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.getDegree(), polynomial.getDegree());
		double[] newCoefficients = new double[maxDegree + 1];
		for (int i = 0; i <= maxDegree; i++) {
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		if (a == 0.0) {
			return new Polynomial();
		}
		int degree = this.getDegree();
		double[] newCoefficients = new double[degree + 1];
		for (int i = 0; i <= degree; i++) {
			newCoefficients[i] = this.getCoefficient(i) * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		double powerOfX = 1.0; // x^0
		int degree = this.getDegree();
		for (int i = 0; i <= degree; i++) {
			result += this.getCoefficient(i) * powerOfX;
			powerOfX = powerOfX * x;
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int degree = this.getDegree();
		if (degree == 0) {
			return new Polynomial();
		}
		double[] newCoefficients = new double[degree];
		for (int i = 0; i < degree; i++) {
			newCoefficients[i] = this.getCoefficient(i + 1) * (i + 1);
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		Polynomial secondDerivative = firstDerivative.getFirstDerivation();
		return firstDerivative.computePolynomial(x) == 0.0 && secondDerivative.computePolynomial(x) != 0.0;
	}
}
