// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.dama;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_z {
    Palco m_palco;
    Golpes_pecas m_golpes_pecas;
    Golpes_vidro m_golpes_vidro;
    Golpes_dama m_golpes_dama;
    Mundo m_mundo;
    Poses m_poses;
    Comum m_comum;
    private static final Ps p1 = new Ps("su");
    private static final Ps p2 = new Ps("cl");
    private static final Ps p3 = new Ps("mx");
    private static final Ps p4 = new Ps("eo");
    private static final Ps p5 = new Ps("lento");
    private static final Ps p6 = new Ps("v");
    private static final Ps p7 = new Ps("TAU");
    private static final Ps p8 = new Ps("push");
    private static final Ps p9 = new Ps("comum");
    private static final Ps p10 = new Ps("U");
    private static final Ps p11 = new Ps("M");
    private static final Ps p12 = new Ps("z");
    private static final Ps p13 = new Ps("gy");
    private static final Ps p14 = new Ps("yaw");
    private static final Ps p15 = new Ps("fase");
    private static final Ps p16 = new Ps("frente");
    private static final Ps p17 = new Ps("p");
    private static final Ps p18 = new Ps("U");
    private static final Ps p19 = new Ps("ver");
    private static final Ps p20 = new Ps("velha");
    private static final Ps p21 = new Ps("th");
    private static final Ps p22 = new Ps("em");
    private static final Ps p23 = new Ps("limpo");
    private static final Ps p24 = new Ps("limpo");
    private static final Ps p25 = new Ps("corpo");
    private static final Ps p26 = new Ps("q");
    private static final Ps p27 = new Ps("uLarg");
    private static final Ps p28 = new Ps("value");
    private static final Ps p29 = new Ps("em");
    private static final Ps p30 = new Ps("em");
    private static final Ps p31 = new Ps("em");
    private static final Ps p32 = new Ps("em");
    private static final Ps p33 = new Ps("em");
    private static final Ps p34 = new Ps("em");
    private static final Ps p35 = new Ps("uDark");
    private static final Ps p36 = new Ps("value");
    private static final Ps p37 = new Ps("uBola");
    private static final Ps p38 = new Ps("value");
    private static final Ps p39 = new Ps("uBr");
    private static final Ps p40 = new Ps("value");
    private static final Ps p41 = new Ps("uAlc");
    private static final Ps p42 = new Ps("value");
    private static final Ps p43 = new Ps("uLuz");
    private static final Ps p44 = new Ps("value");
    private static final Forma F0 = Forma.de("t", "hip", "fr", "fl", "lean", "ra", "la", "re", "le", "hp", "ease");
    private static final Forma F1 = Forma.de("t", "hip", "fr", "fl", "lean", "ra", "la", "hp", "ease");
    private static final Forma F2 = Forma.de("t", "hip", "fr", "fl", "lean", "cy", "ra", "la", "re", "hp", "ease");
    private static final Forma F3 = Forma.de("t", "hip", "fr", "fl", "lean", "cy", "ra", "la", "re", "xr", "hp", "ease");
    private static final Forma F4 = Forma.de("skin", "path");
    private static final Forma F5 = Forma.de("novo");
    private static final Forma F6 = Forma.de("length");
    private static final Forma F7 = Forma.de("p", "v", "g", "t", "dura", "cai", "estica", "cor");
    private static final Forma F8 = Forma.de("p", "v", "g", "t", "dura", "s");
    private static final Forma F9 = Forma.de("p", "r", "t", "dura", "f");
    private static final Forma F10 = Forma.de("freq", "sem", "caco", "uVe", "uRaio", "uAbre", "uVida", "uLanca", "uGrav", "uFreio", "uQuente", "p");
    private static final Forma F11 = Forma.de("freq", "sem", "caco", "uVe", "parte", "uRaio", "uAbre", "uVida", "uLanca", "uGrav", "uFreio", "uQuente", "p");
    private static final Forma F12 = Forma.de("c", "n", "r", "t", "dura", "f");
    private static final Forma F13 = Forma.de("olho", "alvo", "D", "lado", "alto", "solto", "fov");
    private static final Forma F14 = Forma.de("alvo");
    private static final Forma F15 = Forma.de("olha", "D", "lado", "alto", "bate", "solto", "fov");
    private static final Forma F16 = Forma.de("s", "x", "z", "yaw", "vento", "sum", "res", "abre", "sobe");
    Jo C_1849;
    Jo V_1850;
    Jo D_1851;
    double TAU_1853 = Double.NaN;
    double INI_1854 = Double.NaN;
    double SUM_1855 = Double.NaN;
    double VEL_1856 = Double.NaN;
    V3 EN_1857;
    double FIM_1858 = Double.NaN;
    double PASSOS_1859 = Double.NaN;
    Arr PT_1860;
    Curva cur_1862;
    double LEN_1863 = Double.NaN;
    double DUR_1864 = Double.NaN;
    double PARA_1865 = Double.NaN;
    double BATE_1866 = Double.NaN;
    Jo P0_1879;
    Fn PO_1880;
    double B_1881 = Double.NaN;
    Fn PB_1882;
    Object dama_1883;
    Object fa_1884;
    Object po_1885;
    Object cla_1886;
    Object cac_1887;
    Object cac2_1888;
    Object an_1889;

    void liga(Tudo t) {
        m_palco = t.palco;
        m_golpes_pecas = t.golpes_pecas;
        m_golpes_vidro = t.golpes_vidro;
        m_golpes_dama = t.golpes_dama;
        m_mundo = t.mundo;
        m_poses = t.poses;
        m_comum = t.comum;
    }
    void inicia() {
        inicio0();
        inicio1();
    }

    private static final class Q3943 {
        Object eu_;
        Jo P_1895;
        Jo U_1896;
        Jo M_1897;
        Fn r_1898;
        Fn rr_1899;
        Arr K_1902;
        Arr Q_1903;
        double lado_1909;
        V3 H_1919;
    }

    private static final class Q3950 {
        Object eu_;
        double t_1938;
        Jo e_1939;
        Jo P_1940;
        Jo U_1941;
        String ver_1942;
        V3 p_1943;
        boolean inv_1944;
        double cor_1945;
        Object s_1946;
        double yaw_1948;
        double y2_1949;
        double sum_1951;
        double res_1952;
        double q_1953;
        Jo I_1954;
        double pr_1955;
        double ol_1956;
        double b_1957;
        double d_1958;
        double k_1959;
        double l_1960;
        double q_1961;
    }

    Object path_3938() {
return this.EN_1857.clone();
    }

    Arr depois_3942() {
return new Arr();
    }

    Object monta_3943(Jo P_1895p) {
final Q3943 q3943 = new Q3943();
q3943.eu_ = null;
q3943.P_1895 = P_1895p;
this.monta_3943_1(q3943);
this.monta_3943_2(q3943);
this.monta_3943_3(q3943);
return null;
    }

    Object estado_3944(double t_1925, Jo e_1926) {
final V3 p_1927 = this.ponto_4325(t_1925);
p13.pd(e_1926, 0.);
p14.pd(e_1926, 0.);
p15.pd(e_1926, 0.);
p16.pd(e_1926, 0.);
Js.nada((V3) (p17.p(e_1926, p_1927)));
return null;
    }

    Jo camera_3945(double t_1928, Jo e_1929, double k_1930) {
final V3 p_1931 = this.ponto_4325(t_1928);
final double c_1932 = (this.m_mundo.su_3702((t_1928 - this.SUM_1855) / 0.6)) * ((1. - (this.m_mundo.su_3702((((t_1928 - this.BATE_1866) - 0.5)) / 1.))));
final double b_1933 = (t_1928 > this.BATE_1866) ? (Js.exp((-(t_1928 - this.BATE_1866)) * 5.)) : 0.;
return new Jo(F13, this.m_golpes_pecas.v_3798(p_1931.x, 1.62, p_1931.z), (this.EN_1857.clone()).setY(1.25), (Object) ((4.4 - ((0.9 * k_1930) * ((1. - (this.m_mundo.su_3702((t_1928 - this.SUM_1855) / 0.4)))))) + ((0.5 * c_1932) * k_1930)), (Object) (1.35), (Object) (0.35 + ((0.35 * c_1932) * k_1930)), (Object) (1.), (Object) (70. + (k_1930 * ((((7. * c_1932) * ((1. - (this.m_mundo.su_3702((t_1928 - this.PARA_1865) / 0.4))))) - (6. * b_1933))))));
    }

    Jo olhos_3946(Object t_1934) {
return new Jo(F14, (this.EN_1857.clone()).setY(1.4));
    }

    Jo contra_3947(double t_1935) {
final V3 p_1936 = this.ponto_4325(t_1935);
return new Jo(F15, (t_1935 < 3.6) ? (this.m_golpes_pecas.v_3798(this.m_palco.mx_3751(0., 4., this.m_mundo.su_3702((t_1935 - this.SUM_1855) / 1.)), 1.1, this.m_palco.mx_3751(0., 4., this.m_mundo.su_3702((t_1935 - this.SUM_1855) / 1.4)))) : (this.m_golpes_pecas.v_3798(this.m_palco.mx_3751(4., 6., this.m_mundo.su_3702((t_1935 - 3.6) / 0.8)), 1.1, this.m_palco.mx_3751(4., 10., this.m_mundo.su_3702((t_1935 - 3.6) / 0.8)))), (Object) (4.6), (Object) (1.3), (Object) (0.5), (Object) (1000000000.), (Object) (2.), (Object) (70.));
    }

    V3 foco_3948() {
return this.m_golpes_pecas.v_3798(3., 1., 8.);
    }

    double tremor_3949(double t_1937) {
return (t_1937 > this.BATE_1866) ? (0.1 * (Js.exp((-(t_1937 - this.BATE_1866)) * 9.))) : 0.;
    }

    Object quadro_3950(double t_1938p, Jo e_1939p, Jo P_1940p) {
final Q3950 q3950 = new Q3950();
q3950.eu_ = null;
q3950.t_1938 = t_1938p;
q3950.e_1939 = e_1939p;
q3950.P_1940 = P_1940p;
this.quadro_3950_1(q3950);
this.quadro_3950_2(q3950);
this.quadro_3950_3(q3950);
return null;
    }

    double sobeY_4324(double t_1891) {
return this.m_palco.mx_3751(-0.15, 2.35, this.m_mundo.su_3702((((t_1891 - this.INI_1854) - 0.12)) / (((this.SUM_1855 - this.INI_1854) - 0.1))));
    }

    V3 ponto_4325(double t_1875) {
return this.cur_1862.getPointAt(this.m_palco.cl_3750((this.and_4451(t_1875)) / this.LEN_1863, (Object) null, (Object) null));
    }

    double rumo_4326(double t_1877) {
final V3 d_1878 = this.cur_1862.getTangentAt(this.m_palco.cl_3750((this.and_4451(t_1877)) / this.LEN_1863, (Object) (0.), (Object) (0.985)));
return Js.atan2(d_1878.x, d_1878.z);
    }

    Jo corrida_4328(Object t_1962, Object k_1963) {
final double a_1964 = (Js.n(t_1962)) * 13.4;
final Tudo.LArr_O q_1965 = (s_1966) -> {
return new Arr((Object) ((Js.n(s_1966)) * 1.9), (Object) (((Math.max(0., Js.sin(a_1964 + ((((Js.n(s_1966)) > 0.) ? 0. : Math.PI))))) * 3.8) * (Js.n(k_1963))), (Object) ((((Js.cos(a_1964 + ((((Js.n(s_1966)) > 0.) ? 0. : Math.PI)))) * 6.6) * (Js.n(k_1963))) + 0.5));
};
final double w_1967 = ((Js.sin(a_1964)) * 20.) * (Js.n(k_1963));
return new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) (11.5 - ((0.5 * (Js.n(k_1963))) * (Math.abs(Js.cos(a_1964))))), (Object) (0.))).com("fr", q_1965.c((Object) (-1.))).com("fl", q_1965.c((Object) (1.))).com("lean", (Object) (20. * (Js.n(k_1963)))).com("ra", new Arr((Object) (34.), (Object) ((-64.) + w_1967))).com("la", new Arr((Object) (-34.), (Object) ((-64.) - w_1967))).com("re", (Object) (0.3)).com("le", (Object) (0.3)).com("hp", (Object) ((-8.) * (Js.n(k_1963)))).com("cy", (Object) ((5. * (Js.n(k_1963))) * (Js.sin(a_1964))));
    }

    double lerpA_4329(double a_1968, double b_1969, double k_1970) {
double d_1971 = b_1969 - a_1968;
d_1971 = Js.atan2(Js.sin(d_1971), Js.cos(d_1971));
return a_1968 + (d_1971 * k_1970);
    }

    double and_4451(double t_1868) {
final double q_1869 = t_1868 - this.SUM_1855;
final double a_1870 = 0.18;
double s_1871 = (q_1869 <= 0.) ? 0. : ((q_1869 < a_1870) ? (((this.VEL_1856 * q_1869) * q_1869) / (2. * a_1870)) : (this.VEL_1856 * ((q_1869 - (a_1870 / 2.)))));
final double fimm_1872 = this.LEN_1863 - 0.9;
if ((s_1871 > fimm_1872)) {
final double e_1873 = s_1871 - fimm_1872;
s_1871 = fimm_1872 + (0.9 * ((1. - (Js.exp((-e_1873) / 0.9)))));
}
return Math.min(s_1871, this.LEN_1863);
    }

    private Object monta_3943_1(final Q3943 q3943) {

q3943.U_1896 = (Jo) (p10.g(q3943.P_1895));
q3943.M_1897 = (Jo) (p11.g(q3943.P_1895));
q3943.r_1898 = this.m_mundo.semente_3700((Object) (5.));
q3943.rr_1899 = ((Fn) (eu4323, a4323) -> {
final Object a_1900 = Js.arg(a4323, 0);
final Object b_1901 = Js.arg(a4323, 1);
return Js.soma(a_1900, (Object) ((((Js.n(b_1901)) - (Js.n(a_1900)))) * (Js.n(Js.ch(q3943.r_1898)))));
});
this.m_golpes_dama.lugar_3929(q3943.U_1896);
this.dama_1883 = Js.novo(this.m_golpes_dama.Dama_1673, q3943.P_1895);
q3943.K_1902 = new Arr();
q3943.Q_1903 = new Arr();
{
double i_1904 = 0.;
for (; (i_1904 < 170.); i_1904 = i_1904 + 1.) {
final double t_1905 = (this.INI_1854 + 0.15) + ((((this.SUM_1855 - this.INI_1854) - 0.1)) * (i_1904 / 170.));
final double a_1906 = (Js.n(Js.ch(q3943.r_1898))) * this.m_golpes_pecas.TAU_976;
final double y_1907 = this.sobeY_4324(t_1905);
final double R_1908 = Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (0.42)));
q3943.K_1902.push(new Jo(F7, this.m_golpes_pecas.v_3798((Js.cos(a_1906)) * R_1908, Math.max(0.05, y_1907 + (Js.n(Js.ch(q3943.rr_1899, (Object) (-0.08), (Object) (0.08))))), ((Js.sin(a_1906)) * R_1908) * 0.7), this.m_golpes_pecas.v_3798((Js.cos(a_1906)) * (Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (1.3)))), Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (1.5))), (Js.sin(a_1906)) * (Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (1.3))))), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.006), (Object) (0.017)))), (Object) (t_1905), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.3), (Object) (0.8)))), (Object) (-0.6), (Object) (0.5), (Object) (((i_1904 % 5.) == 0.) ? 2. : 3.)));
}
}
q3943.lado_1909 = 1.;
return Js.SEGUE;
    }

    private Object monta_3943_2(final Q3943 q3943) {

{
double t_1910 = this.SUM_1855 + 0.1;
for (; (t_1910 < (((Js.b(this.PASSOS_1859)) ? this.PARA_1865 : 0.))); t_1910 = t_1910 + 0.235) {
q3943.lado_1909 = -q3943.lado_1909;
final V3 p_1911 = this.ponto_4325(t_1910);
final double y_1912 = this.rumo_4326(t_1910);
final double fx_1913 = Js.sin(y_1912);
final double fz_1914 = Js.cos(y_1912);
final V3 q_1915 = this.m_golpes_pecas.v_3798(p_1911.x + ((fz_1914 * 0.14) * q3943.lado_1909), 0.02, p_1911.z - ((fx_1913 * 0.14) * q3943.lado_1909));
{
double i_1916 = 0.;
for (; (i_1916 < 4.); i_1916 = i_1916 + 1.) {
q3943.Q_1903.push(new Jo(F8, (q_1915.clone()).add(this.m_golpes_pecas.v_3798(Js.n(Js.ch(q3943.rr_1899, (Object) (-0.1), (Object) (0.1))), 0., Js.n(Js.ch(q3943.rr_1899, (Object) (-0.1), (Object) (0.1))))), this.m_golpes_pecas.v_3798(((-fx_1913) * (Js.n(Js.ch(q3943.rr_1899, (Object) (0.3), (Object) (1.3))))) + (Js.n(Js.ch(q3943.rr_1899, (Object) (-0.3), (Object) (0.3)))), Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (0.5))), ((-fz_1914) * (Js.n(Js.ch(q3943.rr_1899, (Object) (0.3), (Object) (1.3))))) + (Js.n(Js.ch(q3943.rr_1899, (Object) (-0.3), (Object) (0.3))))), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.05), (Object) (0.12)))), (Object) (t_1910 + (0.01 * i_1916)), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.35), (Object) (0.6)))), new Arr((Object) (Js.n(Js.ch(q3943.r_1898))), (Object) (Js.n(Js.ch(q3943.r_1898))), (Object) (Js.n(Js.ch(q3943.r_1898))))));
}
}
{
double i_1917 = 0.;
for (; (i_1917 < 5.); i_1917 = i_1917 + 1.) {
final double h_1918 = Js.n(Js.ch(q3943.rr_1899, (Object) (0.1), (Object) (1.5)));
q3943.K_1902.push(new Jo(F7, this.m_golpes_pecas.v_3798(p_1911.x + (Js.n(Js.ch(q3943.rr_1899, (Object) (-0.2), (Object) (0.2)))), h_1918, p_1911.z + (Js.n(Js.ch(q3943.rr_1899, (Object) (-0.2), (Object) (0.2))))), this.m_golpes_pecas.v_3798((-fx_1913) * (Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (1.)))), Js.n(Js.ch(q3943.rr_1899, (Object) (-0.1), (Object) (0.5))), (-fz_1914) * (Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (1.))))), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.012), (Object) (0.026)))), (Object) (t_1910 + (Js.n(Js.ch(q3943.rr_1899, (Object) (0.), (Object) (0.14))))), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.18), (Object) (0.5)))), (Object) (0.), (Object) (0.4), (Object) (((i_1917 % 3.) == 0.) ? 2. : 3.)));
}
}
}
}
q3943.H_1919 = this.m_golpes_pecas.v_3798(0.2, 1.25, 12.55);
{
double i_1920 = 0.;
for (; (i_1920 < 90.); i_1920 = i_1920 + 1.) {
final V3 d_1921 = this.m_golpes_pecas.cone_3876(q3943.r_1898, this.m_golpes_pecas.v_3798(0., 0.1, -1.), 1.3);
q3943.K_1902.push(new Jo(F7, q3943.H_1919.clone(), d_1921.multiplyScalar(Js.n(Js.ch(q3943.rr_1899, (Object) (3.), (Object) (13.)))), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.01), (Object) (0.028)))), (Object) (this.BATE_1866 + (0.01 * (Js.n(Js.ch(q3943.r_1898))))), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (0.55)))), (Object) (7.), (Object) (1.2), (Object) (((i_1920 % 6.) == 0.) ? 2. : 0.)));
}
}
return Js.SEGUE;
    }

    private Object monta_3943_3(final Q3943 q3943) {

{
double i_1922 = 0.;
for (; (i_1922 < 26.); i_1922 = i_1922 + 1.) {
final double a_1923 = (Js.n(Js.ch(q3943.r_1898))) * this.m_golpes_pecas.TAU_976;
q3943.Q_1903.push(new Jo(F8, this.m_golpes_pecas.v_3798(this.EN_1857.x + ((Js.cos(a_1923)) * 0.3), 0.02, this.EN_1857.z + ((Js.sin(a_1923)) * 0.3)), this.m_golpes_pecas.v_3798((Js.cos(a_1923)) * (Js.n(Js.ch(q3943.rr_1899, (Object) (1.), (Object) (3.4)))), Js.n(Js.ch(q3943.rr_1899, (Object) (0.2), (Object) (0.8))), ((Js.sin(a_1923)) * (Js.n(Js.ch(q3943.rr_1899, (Object) (1.), (Object) (3.4))))) - 1.5), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.1), (Object) (0.24)))), (Object) (this.BATE_1866 + 0.02), (Object) (Js.n(Js.ch(q3943.rr_1899, (Object) (0.45), (Object) (0.9)))), new Arr((Object) (Js.n(Js.ch(q3943.r_1898))), (Object) (Js.n(Js.ch(q3943.r_1898))), (Object) (Js.n(Js.ch(q3943.r_1898))))));
}
}
this.fa_1884 = Js.novo(this.m_golpes_pecas.Faiscas_1087, q3943.P_1895, q3943.K_1902);
this.po_1885 = Js.novo(this.m_golpes_pecas.Poeiras_1099, q3943.P_1895, q3943.Q_1903);
this.cla_1886 = Js.novo(this.m_golpes_pecas.Claroes_1105, q3943.P_1895, new Arr(new Jo(F9, q3943.H_1919, (Object) (0.9), (Object) (this.BATE_1866 - 0.01), (Object) (0.16), (Object) (0.8))));
this.cac_1887 = Js.novo(this.m_golpes_vidro.Cacos_1567, q3943.P_1895, new Jo(F10, (Object) (3.), (Object) (9.), (Object) (1.), (Object) (0.3), (Object) (0.8), (Object) (0.), (Object) (0.9), (Object) (2.6), (Object) (1.6), (Object) (3.), (Object) (7.), this.m_golpes_pecas.v_3798(0.25, 1., 13.55)));
this.cac2_1888 = Js.novo(this.m_golpes_vidro.Cacos_1567, q3943.P_1895, new Jo(F11, (Object) (3.), (Object) (21.), (Object) (2.), (Object) (0.45), ((Fn) (eu4327, a4327) -> {
final Object a_1924 = Js.arg(a4327, 0);
return (Object) ((p12.d(a_1924)) < (-0.2));
}), (Object) (0.75), (Object) (0.05), (Object) (0.7), (Object) (6.), (Object) (2.), (Object) (3.4), (Object) (9.), this.m_golpes_pecas.v_3798(0.2, 1.25, 12.9)));
this.an_1889 = Js.novo(this.m_golpes_vidro.AneisAr_1544, q3943.P_1895, new Arr(new Jo(F12, this.m_golpes_pecas.v_3798(0.2, 1.25, 12.35), this.m_golpes_pecas.v_3798(0., 0., 1.), (Object) (1.9), (Object) (this.BATE_1866), (Object) (0.4), (Object) (1.)), new Jo(F12, this.m_golpes_pecas.v_3798(0.2, 1.25, 11.4), this.m_golpes_pecas.v_3798(0., 0., 1.), (Object) (1.3), (Object) (this.BATE_1866 + 0.06), (Object) (0.4), (Object) (0.7)), new Jo(F12, this.m_golpes_pecas.v_3798(0., 1., 0.), this.m_golpes_pecas.v_3798(0., 1., 0.), (Object) (1.5), (Object) (this.INI_1854 + 0.2), (Object) (0.6), (Object) (0.8)), new Jo(F12, this.m_golpes_pecas.v_3798(0., 2.1, 0.), this.m_golpes_pecas.v_3798(0., 1., 0.), (Object) (1.2), (Object) (this.SUM_1855 - 0.12), (Object) (0.5), (Object) (0.8))));
return Js.SEGUE;
    }

    private Object quadro_3950_1(final Q3950 q3950) {

q3950.U_1941 = (Jo) (p18.g(q3950.P_1940));
q3950.ver_1942 = (String) (p19.g(this.m_palco.estado_564));
q3950.p_1943 = this.ponto_4325(q3950.t_1938);
q3950.inv_1944 = (q3950.t_1938 > this.SUM_1855) && (q3950.t_1938 < this.BATE_1866);
q3950.cor_1945 = (this.m_mundo.su_3702((((q3950.t_1938 - this.SUM_1855) - 0.12)) / 0.2)) * ((1. - (this.m_mundo.su_3702((((q3950.t_1938 - this.PARA_1865) + 0.28)) / 0.25))));
q3950.s_1946 = !((Js.b(p20.g(this.m_palco.estado_564)))) ? (this.m_poses.poseZ_3933(q3950.t_1938 * 20., (Object) (q3950.cor_1945))) : ((q3950.t_1938 < (this.SUM_1855 + 0.2)) ? (Js.ch(this.PO_1880, (Object) (q3950.t_1938))) : ((q3950.t_1938 > (this.PARA_1865 - 0.2)) ? (Js.ch(this.PB_1882, (Object) (q3950.t_1938))) : (this.m_palco.um_3744(true ? (this.corrida_4328((Object) (q3950.t_1938), (Object) (q3950.cor_1945))) : (new Jo())))));
q3950.yaw_1948 = (q3950.t_1938 < this.SUM_1855) ? 0. : ((this.m_palco.mx_3751(this.rumo_4326(q3950.t_1938), Math.PI, 0.)) * 1.);
q3950.y2_1949 = (q3950.t_1938 > (this.PARA_1865 - 0.5)) ? (this.lerpA_4329(this.rumo_4326(Math.min(q3950.t_1938, this.PARA_1865 - 0.1)), Js.atan2(this.EN_1857.x - q3950.p_1943.x, this.EN_1857.z - q3950.p_1943.z), this.m_mundo.su_3702((((q3950.t_1938 - this.PARA_1865) + 0.5)) / 0.45))) : ((q3950.t_1938 < (this.SUM_1855 + 0.2)) ? (this.lerpA_4329(0., this.rumo_4326(q3950.t_1938), this.m_mundo.su_3702((((q3950.t_1938 - this.SUM_1855) + 0.1)) / 0.3))) : (this.rumo_4326(q3950.t_1938)));
q3950.sum_1951 = (q3950.t_1938 < (this.INI_1854 + 0.1)) ? (-99.) : ((q3950.t_1938 < (this.SUM_1855 + 0.1)) ? (this.sobeY_4324(q3950.t_1938)) : ((q3950.t_1938 < (this.BATE_1866 - 0.02)) ? 9. : ((q3950.t_1938 < (this.BATE_1866 + 0.2)) ? (this.m_palco.mx_3751(2.3, -0.3, this.m_palco.eo_3753((((q3950.t_1938 - this.BATE_1866) + 0.02)) / 0.2, (Object) (1.6)))) : (-99.))));
q3950.res_1952 = (q3950.inv_1944 && ((Js.eq(q3950.ver_1942, "dono")) || (Js.eq(q3950.ver_1942, "rosto")))) ? 0.3 : (q3950.inv_1944 ? 0. : ((q3950.t_1938 < this.BATE_1866) ? (((0.25 * ((1. - (this.m_mundo.su_3702((q3950.t_1938 - this.SUM_1855) / 0.25))))) * (((Js.eq(q3950.ver_1942, "dono")) ? 1. : 1.))) + (((Js.eq(q3950.ver_1942, "dono")) ? (0.3 * (this.m_mundo.su_3702((q3950.t_1938 - this.SUM_1855) / 0.25))) : 0.))) : 0.));
return Js.SEGUE;
    }

    private Object quadro_3950_2(final Q3950 q3950) {

if (((p21.d(q3950.e_1939)) < 0.)) {
p22.c(this.dama_1883, (Object) (q3950.t_1938), new Jo(F16, q3950.s_1946, (Object) (q3950.p_1943.x), (Object) (q3950.p_1943.z), (Object) (q3950.y2_1949), (Object) (0.1 + (0.75 * q3950.cor_1945)), (Object) ((Js.b(p23.g(this.m_palco.estado_564))) ? (-99.) : q3950.sum_1951), (Object) ((Js.b(p24.g(this.m_palco.estado_564))) ? 0. : q3950.res_1952), (Object) ((q3950.t_1938 < this.SUM_1855) ? (0.5 * (this.m_mundo.su_3702((q3950.t_1938 - this.INI_1854) / 0.4))) : ((q3950.t_1938 > this.BATE_1866) ? (0.5 * (Js.exp((-(q3950.t_1938 - this.BATE_1866)) * 2.))) : 0.)), (Object) ((q3950.t_1938 < this.SUM_1855) ? (0.35 * (this.m_mundo.su_3702((q3950.t_1938 - this.INI_1854) / 0.5))) : 0.)));
}
p28.pd((Jo) (p27.g((Jo) (p26.g((Jo) (p25.g(this.dama_1883)))))), 0.38);
{
q3950.q_1953 = q3950.t_1938 - this.BATE_1866;
q3950.I_1954 = this.m_palco.inim_586;
if ((q3950.q_1953 < 0.)) {
q3950.pr_1955 = this.m_mundo.su_3702((((q3950.t_1938 - this.SUM_1855) - 0.1)) / 0.4);
q3950.ol_1956 = q3950.pr_1955 * (((1.05 * (Js.sin((q3950.t_1938 - this.SUM_1855) * 2.1))) + (0.25 * (Js.sin((q3950.t_1938 - this.SUM_1855) * 5.3)))));
q3950.b_1957 = Math.PI + (q3950.ol_1956 * 0.55);
this.m_palco.pose_3758(this.m_palco.inim_586, this.m_palco.um_3744(new Jo().copiaDe(this.m_golpes_dama.stand_3928(q3950.t_1938, 0.)).com("cy", (Object) (q3950.ol_1956 * 18.)).com("lean", (Object) (6. + (5. * q3950.pr_1955))).com("hp", (Object) ((4. * q3950.pr_1955) * (Js.sin(q3950.t_1938 * 3.))))));
this.m_palco.poe_3757(this.m_palco.inim_586, this.EN_1857.x, 0., this.EN_1857.z, q3950.b_1957);
} else {
q3950.d_1958 = 3.1 * ((1. - (Js.exp((-q3950.q_1953) * 3.6))));
q3950.k_1959 = Js.exp((-q3950.q_1953) * 4.);
q3950.l_1960 = this.m_mundo.su_3702((q3950.q_1953 - 0.9) / 0.6);
this.m_palco.pose_3758(this.m_palco.inim_586, this.m_palco.um_3744(new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) (11.6 - ((2.6 * (this.m_mundo.su_3702(q3950.q_1953 / 0.25))) * (1. - q3950.l_1960))), (Object) (0.))).com("fr", new Arr((Object) (-2.6), (Object) (0.), (Object) (3. - (2. * q3950.l_1960)))).com("fl", new Arr((Object) (2.6), (Object) (1.6 * q3950.k_1959), (Object) ((-4.5) + (3. * q3950.l_1960)))).com("lean", (Object) (((44. * (this.m_mundo.su_3702(q3950.q_1953 / 0.1))) * (1. - q3950.l_1960)) + 6.)).com("ra", new Arr((Object) (40.), (Object) (this.m_palco.mx_3751(20., -60., this.m_mundo.su_3702(q3950.q_1953 / 0.7))))).com("la", new Arr((Object) (-40.), (Object) (this.m_palco.mx_3751(26., -60., this.m_mundo.su_3702(q3950.q_1953 / 0.7))))).com("hp", (Object) ((-34.) * q3950.k_1959))));
this.m_palco.poe_3757(this.m_palco.inim_586, this.EN_1857.x, 0., this.EN_1857.z - q3950.d_1958, Math.PI);
}
}
p29.c(this.fa_1884, (Object) (q3950.t_1938));
p30.c(this.po_1885, (Object) (q3950.t_1938));
p31.c(this.cla_1886, (Object) (q3950.t_1938));
p32.c(this.cac_1887, (Object) ((q3950.t_1938 - this.BATE_1866) + 0.02));
p33.c(this.cac2_1888, (Object) (q3950.t_1938 - this.BATE_1866));
p34.c(this.an_1889, (Object) (q3950.t_1938));
p36.pd((Jo) (p35.g(q3950.U_1941)), 0.);
q3950.q_1961 = q3950.t_1938 - this.BATE_1866;
return Js.SEGUE;
    }

    private Object quadro_3950_3(final Q3950 q3950) {

Js.nada(((V3) (p38.g((Jo) (p37.g(q3950.U_1941))))).copy((q3950.q_1961 > (-0.05)) ? (this.m_golpes_pecas.v_3798(0.2, 1.3, 12.7)) : (this.m_golpes_pecas.v_3798(0., Math.max(0.2, this.sobeY_4324(q3950.t_1938)), 0.3))));
p40.pd((Jo) (p39.g(q3950.U_1941)), 0.3);
p42.pd((Jo) (p41.g(q3950.U_1941)), (q3950.q_1961 > (-0.05)) ? 6. : 2.6);
p44.pd((Jo) (p43.g(q3950.U_1941)), (q3950.q_1961 > 0.) ? (0.5 * (Js.exp((-q3950.q_1961) * 8.))) : ((0.22 * (this.m_mundo.su_3702((q3950.t_1938 - this.INI_1854) / 0.2))) * ((1. - (this.m_mundo.su_3702((((q3950.t_1938 - this.SUM_1855) + 0.1)) / 0.2))))));
this.m_palco.f_3775(new Arr((Object) (0.9), (Object) (0.97), (Object) (1.)), 0.12, 2., q3950.q_1961 * 20.);
if (((q3950.q_1961 > 0.) && (q3950.q_1961 < 0.3))) {
this.m_palco.f_3774(this.m_golpes_pecas.v_3798(0.2, 1.2, 12.3), 3.4, 0.5 * ((1. - (q3950.q_1961 / 0.3))), 2., (Object) ((this.m_palco.eo_3753(q3950.q_1961 / 0.3, (Object) (2.))) * 0.9), (Object) (0.2));
}
return Js.SEGUE;
    }

    private void inicio0() {
{
this.C_1849 = this.m_golpes_pecas.Cla_1021;
this.V_1850 = this.m_golpes_vidro.Vid_1604;
this.D_1851 = this.m_golpes_dama.Da_1706;
this.TAU_1853 = Js.n(p7.g(this.C_1849));
}
{
this.INI_1854 = 0.3;
this.SUM_1855 = 1.05;
this.VEL_1856 = 5.612 * 1.4;
this.EN_1857 = this.m_golpes_pecas.v_3798(0.2, 0., 12.);
this.FIM_1858 = 7.6;
this.PASSOS_1859 = Tc.par("passos", 1.);
}
{
this.PT_1860 = (new Arr(new Arr((Object) (0.), (Object) (0.)), new Arr((Object) (1.2), (Object) (0.8)), new Arr((Object) (4.6), (Object) (3.4)), new Arr((Object) (7.2), (Object) (7.4)), new Arr((Object) (7.7), (Object) (12.)), new Arr((Object) (5.6), (Object) (16.4)), new Arr((Object) (2.6), (Object) (17.4)), new Arr((Object) (0.9), (Object) (15.6)), new Arr((Object) (0.25), (Object) (13.55)))).map(((Fn) (eu3937, a3937) -> {
final Object p_1861 = Js.arg(a3937, 0);
return this.m_golpes_pecas.v_3798(Js.n(Js.get(p_1861, 0.)), 0., Js.n(Js.get(p_1861, 1.)));
}));
this.cur_1862 = new Curva(this.PT_1860, (Object) (false), "centripetal");
this.LEN_1863 = this.cur_1862.getLength();
this.DUR_1864 = this.LEN_1863 / this.VEL_1856;
}
{
this.PARA_1865 = (this.SUM_1855 + this.DUR_1864) + 0.18;
this.BATE_1866 = this.PARA_1865 + 0.55;
}
{
this.P0_1879 = this.m_golpes_dama.PAR_1687;
this.PO_1880 = this.m_golpes_pecas.chaves_3878(new Arr(new Jo().com("t", (Object) (0.)).copiaDe(this.P0_1879), new Jo().com("t", (Object) (this.INI_1854 * 20.)).copiaDe(this.P0_1879), new Jo(F0, (Object) (12.), new Arr((Object) (0.), (Object) (11.4), (Object) (0.)), new Arr((Object) (-2.), (Object) (0.), (Object) (1.6)), new Arr((Object) (2.), (Object) (0.), (Object) (-1.8)), (Object) (4.), new Arr((Object) (-32.), (Object) (-34.)), new Arr((Object) (32.), (Object) (-30.)), (Object) (0.5), (Object) (0.5), (Object) (10.), "inout"), new Jo(F0, (Object) ((this.SUM_1855 * 20.) - 1.), new Arr((Object) (0.), (Object) (11.9), (Object) (0.)), new Arr((Object) (-2.), (Object) (0.), (Object) (1.6)), new Arr((Object) (2.), (Object) (0.), (Object) (-1.8)), (Object) (-5.), new Arr((Object) (26.), (Object) (52.)), new Arr((Object) (-26.), (Object) (52.)), (Object) (0.), (Object) (0.), (Object) (-12.), "inout"), new Jo(F1, (Object) ((this.SUM_1855 * 20.) + 3.), new Arr((Object) (0.), (Object) (10.9), (Object) (0.6)), new Arr((Object) (-2.), (Object) (0.), (Object) (-4.)), new Arr((Object) (2.), (Object) (0.), (Object) (3.6)), (Object) (16.), new Arr((Object) (40.), (Object) (-50.)), new Arr((Object) (-40.), (Object) (-50.)), (Object) (-4.), "inout")));
}
{
this.B_1881 = this.BATE_1866 * 20.;
this.PB_1882 = this.m_golpes_pecas.chaves_3878(new Arr(new Jo().com("t", (Object) ((this.PARA_1865 * 20.) - 4.)).copiaDe(this.P0_1879).com("lean", (Object) (8.)), new Jo(F2, (Object) (this.B_1881 - 5.), new Arr((Object) (0.), (Object) (10.6), (Object) (-1.4)), new Arr((Object) (-2.4), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (2.6)), (Object) (-6.), (Object) (34.), new Arr((Object) (66.), (Object) (-6.)), new Arr((Object) (-10.), (Object) (8.)), (Object) (0.9), (Object) (0.), "inout"), new Jo(F3, (Object) (this.B_1881 - 0.6), new Arr((Object) (0.), (Object) (10.2), (Object) (2.4)), new Arr((Object) (-2.6), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (6.)), (Object) (16.), (Object) (-26.), new Arr((Object) (-22.), (Object) (4.)), new Arr((Object) (-58.), (Object) (-40.)), (Object) (0.), (Object) (1.12), (Object) (-4.), "in"), new Jo(F3, (Object) (this.B_1881 + 7.), new Arr((Object) (0.), (Object) (10.1), (Object) (2.5)), new Arr((Object) (-2.6), (Object) (0.), (Object) (-4.6)), new Arr((Object) (2.4), (Object) (0.), (Object) (6.)), (Object) (18.), (Object) (-28.), new Arr((Object) (-24.), (Object) (2.)), new Arr((Object) (-60.), (Object) (-42.)), (Object) (0.), (Object) (1.08), (Object) (-4.), "inout"), new Jo().com("t", (Object) (this.B_1881 + 26.)).copiaDe(this.P0_1879).com("ease", "inout"), new Jo().com("t", (Object) (this.B_1881 + 60.)).copiaDe(this.P0_1879).com("ra", new Arr((Object) (22.), (Object) (-74.))).com("ease", "inout")));
}
    }

    private void inicio1() {
{
Js.n(p8.c(this.m_palco.Golpes_566, new Jo().copiaDe((Jo) (p9.g(this.D_1851))).com("id", "z").com("nome", "Z").com("tecla", "véu de refração").com("rival", new Jo(F4, "rival", ((Fn) (e_, a_) -> this.path_3938()))).com("FIM", (Object) (this.FIM_1858)).com("ceuU", this.m_golpes_dama.ceuU_3930()).com("volU", this.m_golpes_pecas.volU_3872()).com("bloom", (Object) (0.3)).com("marcas", new Arr(new Arr((Object) (this.INI_1854), "A onda sobe"), new Arr((Object) (this.SUM_1855), "Sumiu: 5 s, 40% mais rápida"), new Arr((Object) (this.BATE_1866), "Ataca e reaparece"))).com("aquece", new Arr((Object) (0.8), (Object) (2.), (Object) (this.BATE_1866 + 0.05))).com("nota", new Jo(F5, "Uma onda de vidro sobe pelo corpo dela e, por onde passa, ela deixa de existir. Na câmera Dama Astral sobra um contorno bem fraco, pra quem joga não se perder. Em Inimigo e em Livre ela some 100%: só dá pra ver a poeira e o brilho de cada passo. O golpe invisível sai com dano bônus, empurra de leve e encerra o véu.")).acesso("sons", ((Fn) (eu3939, a3939) -> {
return new Arr(Js.junta(new Arr("z_veu", (Object) (this.INI_1854), (Object) (1.), (Object) (this.SUM_1855), (Object) (0.75)), new Arr("z_some", (Object) (this.SUM_1855 - 0.01), (Object) (1.)), new Arr("z_vulto", (Object) (this.SUM_1855), (Object) (1.), (Object) (this.PARA_1865), (Object) (3.76)), Js.esp(Js.from(new Jo(F6, (Object) (Math.max(0., Math.ceil((((this.PARA_1865 - this.SUM_1855) - 0.1)) / 0.235)))), ((Fn) (eu3940, a3940) -> {
final Object __1892 = Js.arg(a3940, 0);
final Object i_1893 = Js.arg(a3940, 1);
return new Arr(("z_passo_") + Js.s((((Js.n(i_1893)) % 6.) + 1.)), (Object) ((this.SUM_1855 + 0.1) + (0.235 * (Js.n(i_1893)))), (Object) ((Js.b((Js.n(i_1893)) % 2.)) ? 0.8 : 1.));
}))), new Arr("z_arma", (Object) (this.PARA_1865), (Object) (1.), (Object) (this.BATE_1866), (Object) (0.55)), new Arr("z_bate", (Object) (this.BATE_1866 - 0.01), (Object) (1.)), new Arr("z_arrasta", (Object) (this.BATE_1866 + 0.12), (Object) (1.))));
}), null).acesso("sons", null, ((Fn) (eu3941, a3941) -> {
final Object __1894 = Js.arg(a3941, 0);
return null;
})).com("depois", ((Fn) (e_, a_) -> this.depois_3942())).com("monta", ((Fn) (e_, a_) -> this.monta_3943((Jo) (Js.arg(a_, 0))))).com("estado", ((Fn) (e_, a_) -> this.estado_3944(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1))))).com("camera", ((Fn) (e_, a_) -> this.camera_3945(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2))))).com("olhos", ((Fn) (e_, a_) -> this.olhos_3946(Js.arg(a_, 0)))).com("contra", ((Fn) (e_, a_) -> this.contra_3947(Js.n(Js.arg(a_, 0))))).com("orbL", new Arr((Object) (-2.), (Object) (0.34), (Object) (17.))).com("foco", ((Fn) (e_, a_) -> this.foco_3948())).com("tremor", ((Fn) (e_, a_) -> (Object) (this.tremor_3949(Js.n(Js.arg(a_, 0)))))).com("quadro", ((Fn) (e_, a_) -> this.quadro_3950(Js.n(Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),(Jo) (Js.arg(a_, 2)))))));
}
    }
}
