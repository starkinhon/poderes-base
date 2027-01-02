// Gerado por ferramentas/tradutor a partir da prévia aprovada. Não editar à mão: mudar a prévia e traduzir de novo.
package com.starkinhon.soulsend.gerado.mes;

import com.starkinhon.poderes.teatro.*;

@SuppressWarnings({"unused", "RedundantCast", "unchecked"})
public final class Golpes_corpo {
    Golpes_glsl m_golpes_glsl;
    Golpes_pecas m_golpes_pecas;
    Palco m_palco;
    Cena m_cena;
    Fx m_fx;
    Comum m_comum;
    private static final Ps p1 = new Ps("v");
    private static final Ps p2 = new Ps("TAU");
    private static final Ps p3 = new Ps("def");
    private static final Ps p4 = new Ps("inst");
    private static final Ps p5 = new Ps("tubo");
    private static final Ps p6 = new Ps("grade");
    private static final Ps p7 = new Ps("so");
    private static final Ps p8 = new Ps("Lista");
    private static final Ps p9 = new Ps("eixos");
    private static final Ps p10 = new Ps("su");
    private static final Ps p11 = new Ps("cl");
    private static final Ps p12 = new Ps("mx");
    private static final Ps p13 = new Ps("g");
    private static final Ps p14 = new Ps("A");
    private static final Ps p15 = new Ps("A");
    private static final Ps p16 = new Ps("A");
    private static final Ps p17 = new Ps("A");
    private static final Ps p18 = new Ps("tubV");
    private static final Ps p19 = new Ps("tubF");
    private static final Ps p20 = new Ps("ms");
    private static final Ps p21 = new Ps("ms");
    private static final Ps p22 = new Ps("filter");
    private static final Ps p23 = new Ps("ms");
    private static final Ps p24 = new Ps("n");
    private static final Ps p25 = new Ps("m");
    private static final Ps p26 = new Ps("A");
    private static final Ps p27 = new Ps("g");
    private static final Ps p28 = new Ps("forEach");
    private static final Ps p29 = new Ps("L");
    private static final Ps p30 = new Ps("x");
    private static final Ps p31 = new Ps("p");
    private static final Ps p32 = new Ps("p");
    private static final Ps p33 = new Ps("p");
    private static final Ps p34 = new Ps("p");
    private static final Ps p35 = new Ps("q");
    private static final Ps p36 = new Ps("q");
    private static final Ps p37 = new Ps("r");
    private static final Ps p38 = new Ps("rb");
    private static final Ps p39 = new Ps("gi");
    private static final Ps p40 = new Ps("position");
    private static final Ps p41 = new Ps("p");
    private static final Ps p42 = new Ps("p");
    private static final Ps p43 = new Ps("p");
    private static final Ps p44 = new Ps("aN");
    private static final Ps p45 = new Ps("aQ");
    private static final Ps p46 = new Ps("s");
    private static final Ps p47 = new Ps("te");
    private static final Ps p48 = new Ps("mao");
    private static final Ps p49 = new Ps("position");
    private static final Ps p50 = new Ps("aN");
    private static final Ps p51 = new Ps("aQ");
    private static final Ps p52 = new Ps("m");
    private static final Ps p53 = new Ps("m");
    private static final Ps p54 = new Ps("q");
    private static final Ps p55 = new Ps("m");
    private static final Ps p56 = new Ps("clone");
    private static final Ps p57 = new Ps("clone");
    private static final Ps p58 = new Ps("dot");
    private static final Ps p59 = new Ps("m");
    private static final Ps p60 = new Ps("m");
    private static final Ps p61 = new Ps("m");
    private static final Ps p62 = new Ps("m");
    private static final Ps p63 = new Ps("m");
    private static final Ps p64 = new Ps("q");
    private static final Ps p65 = new Ps("uCarga");
    private static final Ps p66 = new Ps("value");
    private static final Ps p67 = new Ps("p");
    private static final Ps p68 = new Ps("p");
    private static final Ps p69 = new Ps("p");
    private static final Ps p70 = new Ps("t");
    private static final Ps p71 = new Ps("n");
    private static final Ps p72 = new Ps("n");
    private static final Ps p73 = new Ps("n");
    private static final Ps p74 = new Ps("dura");
    private static final Ps p75 = new Ps("r0");
    private static final Ps p76 = new Ps("r1");
    private static final Ps p77 = new Ps("fundo");
    private static final Ps p78 = new Ps("cor");
    private static final Ps p79 = new Ps("f");
    private static final Ps p80 = new Ps("freio");
    private static final Ps p81 = new Ps("ondV");
    private static final Ps p82 = new Ps("ondF");
    private static final Ps p83 = new Ps("p");
    private static final Ps p84 = new Ps("p");
    private static final Ps p85 = new Ps("p");
    private static final Ps p86 = new Ps("t");
    private static final Ps p87 = new Ps("d");
    private static final Ps p88 = new Ps("d");
    private static final Ps p89 = new Ps("d");
    private static final Ps p90 = new Ps("dura");
    private static final Ps p91 = new Ps("r");
    private static final Ps p92 = new Ps("torto");
    private static final Ps p93 = new Ps("cor");
    private static final Ps p94 = new Ps("risV");
    private static final Ps p95 = new Ps("risF");
    private static final Ps p96 = new Ps("p");
    private static final Ps p97 = new Ps("p");
    private static final Ps p98 = new Ps("p");
    private static final Ps p99 = new Ps("t");
    private static final Ps p100 = new Ps("R");
    private static final Ps p101 = new Ps("a");
    private static final Ps p102 = new Ps("arco");
    private static final Ps p103 = new Ps("dura");
    private static final Ps p104 = new Ps("r");
    private static final Ps p105 = new Ps("gira");
    private static final Ps p106 = new Ps("sobe");
    private static final Ps p107 = new Ps("cor");
    private static final Ps p108 = new Ps("rodV");
    private static final Ps p109 = new Ps("risF");
    private static final Ps p110 = new Ps("q");
    private static final Ps p111 = new Ps("uAn");
    private static final Ps p112 = new Ps("m");
    private static final Ps p113 = new Ps("material");
    private static final Ps p114 = new Ps("q");
    private static final Ps p115 = new Ps("uAn");
    private static final Ps p116 = new Ps("uAn");
    private static final Ps p117 = new Ps("forEach");
    private static final Ps p118 = new Ps("iA");
    private static final Ps p119 = new Ps("R");
    private static final Ps p120 = new Ps("a");
    private static final Ps p121 = new Ps("h");
    private static final Ps p122 = new Ps("t");
    private static final Ps p123 = new Ps("iB");
    private static final Ps p124 = new Ps("gira");
    private static final Ps p125 = new Ps("sobe");
    private static final Ps p126 = new Ps("g");
    private static final Ps p127 = new Ps("q");
    private static final Ps p128 = new Ps("iA");
    private static final Ps p129 = new Ps("iB");
    private static final Ps p130 = new Ps("folV");
    private static final Ps p131 = new Ps("folF");
    private static final Ps p132 = new Ps("m");
    private static final Ps p133 = new Ps("fim");
    private static final Ps p134 = new Ps("q");
    private static final Ps p135 = new Ps("uK");
    private static final Ps p136 = new Ps("value");
    private static final Ps p137 = new Ps("m");
    private static final Ps p138 = new Ps("fim");
    private static final Ps p139 = new Ps("q");
    private static final Ps p140 = new Ps("helV");
    private static final Ps p141 = new Ps("helF");
    private static final Ps p142 = new Ps("m");
    private static final Ps p143 = new Ps("q");
    private static final Ps p144 = new Ps("funV");
    private static final Ps p145 = new Ps("funF");
    private static final Ps p146 = new Ps("m");
    private static final Ps p147 = new Ps("q");
    private static final Ps p148 = new Ps("chaV");
    private static final Ps p149 = new Ps("chaF");
    private static final Ps p150 = new Ps("m");
    private static final Ps p151 = new Ps("m");
    private static final Ps p152 = new Ps("m");
    private static final Ps p153 = new Ps("chaV");
    private static final Ps p154 = new Ps("chaF");
    private static final Ps p155 = new Ps("ve");
    private static final Ps p156 = new Ps("ver");
    private static final Ps p157 = new Ps("m");
    private static final Ps p158 = new Ps("ve");
    private static final Ps p159 = new Ps("q");
    private static final Ps p160 = new Ps("uTam");
    private static final Ps p161 = new Ps("value");
    private static final Ps p162 = new Ps("q");
    private static final Ps p163 = new Ps("uAbre");
    private static final Ps p164 = new Ps("value");
    private static final Ps p165 = new Ps("q");
    private static final Ps p166 = new Ps("uDz");
    private static final Ps p167 = new Ps("value");
    private static final Ps p168 = new Ps("n");
    private static final Ps p169 = new Ps("a");
    private static final Ps p170 = new Ps("b");
    private static final Ps p171 = new Ps("a");
    private static final Ps p172 = new Ps("b");
    private static final Ps p173 = new Ps("bolV");
    private static final Ps p174 = new Ps("bolF");
    private static final Ps p175 = new Ps("m");
    private static final Ps p176 = new Ps("a");
    private static final Ps p177 = new Ps("p");
    private static final Ps p178 = new Ps("p");
    private static final Ps p179 = new Ps("p");
    private static final Ps p180 = new Ps("r");
    private static final Ps p181 = new Ps("b");
    private static final Ps p182 = new Ps("ach");
    private static final Ps p183 = new Ps("n");
    private static final Ps p184 = new Ps("a");
    private static final Ps p185 = new Ps("b");
    private static final Ps p186 = new Ps("m");
    private static final Ps p187 = new Ps("some");
    private static final Ps p188 = new Ps("visible");
    private static final Ps p189 = new Ps("c");
    private static final Ps p190 = new Ps("a");
    private static final Ps p191 = new Ps("d");
    private static final Ps p192 = new Ps("fenV");
    private static final Ps p193 = new Ps("fenF");
    private static final Ps p194 = new Ps("mi");
    private static final Ps p195 = new Ps("queV");
    private static final Ps p196 = new Ps("queF");
    private static final Ps p197 = new Ps("di");
    private static final Ps p198 = new Ps("mi");
    private static final Ps p199 = new Ps("di");
    private static final Ps p200 = new Ps("c");
    private static final Ps p201 = new Ps("uCe");
    private static final Ps p202 = new Ps("value");
    private static final Ps p203 = new Ps("c");
    private static final Ps p204 = new Ps("uNo");
    private static final Ps p205 = new Ps("value");
    private static final Ps p206 = new Ps("a");
    private static final Ps p207 = new Ps("uRa");
    private static final Ps p208 = new Ps("value");
    private static final Ps p209 = new Ps("a");
    private static final Ps p210 = new Ps("uForca");
    private static final Ps p211 = new Ps("value");
    private static final Ps p212 = new Ps("d");
    private static final Ps p213 = new Ps("uRa");
    private static final Ps p214 = new Ps("value");
    private static final Ps p215 = new Ps("d");
    private static final Ps p216 = new Ps("uForca");
    private static final Ps p217 = new Ps("value");
    private static final Ps p218 = new Ps("d");
    private static final Ps p219 = new Ps("uPu");
    private static final Ps p220 = new Ps("value");
    private static final Ps p221 = new Ps("d");
    private static final Ps p222 = new Ps("uMio");
    private static final Ps p223 = new Ps("value");
    private static final Ps p224 = new Ps("map");
    private static final Ps p225 = new Ps("p");
    private static final Ps p226 = new Ps("r");
    private static final Ps p227 = new Ps("h");
    private static final Ps p228 = new Ps("dura");
    private static final Ps p229 = new Ps("sem");
    private static final Ps p230 = new Ps("gira");
    private static final Ps p231 = new Ps("cor");
    private static final Ps p232 = new Ps("f");
    private static final Ps p233 = new Ps("jorV");
    private static final Ps p234 = new Ps("jorF");
    private static final Ps p235 = new Ps("L");
    private static final Ps p236 = new Ps("L");
    private static final Ps p237 = new Ps("t");
    private static final Ps p238 = new Ps("m");
    private static final Ps p239 = new Ps("dura");
    private static final Ps p240 = new Ps("q");
    private static final Ps p241 = new Ps("uK");
    private static final Ps p242 = new Ps("value");
    private static final Ps p243 = new Ps("carga");
    private static final Ps p244 = new Ps("bor");
    private static final Ps p245 = new Ps("voxV");
    private static final Ps p246 = new Ps("voxF");
    private static final Ps p247 = new Ps("q");
    private static final Ps p248 = new Ps("ruido");
    private static final Ps p249 = new Ps("n");
    private static final Ps p250 = new Ps("px");
    private static final Ps p251 = new Ps("ten");
    private static final Ps p252 = new Ps("r");
    private static final Ps p253 = new Ps("fina");
    private static final Ps p254 = new Ps("curva");
    private static final Ps p255 = new Ps("curva");
    private static final Ps p256 = new Ps("onda");
    private static final Ps p257 = new Ps("add");
    private static final Ps p258 = new Ps("onda");
    private static final Ps p259 = new Ps("bojo");
    private static final Ps p260 = new Ps("bojo");
    private static final Ps p261 = new Ps("s0");
    private static final Ps p262 = new Ps("s1");
    private static final Ps p263 = new Ps("x");
    private static final Ps p264 = new Ps("x");
    private static final Ps p265 = new Ps("y");
    private static final Ps p266 = new Ps("z");
    private static final Ps p267 = new Ps("x");
    private static final Ps p268 = new Ps("y");
    private static final Ps p269 = new Ps("z");
    private static final Ps p270 = new Ps("x");
    private static final Ps p271 = new Ps("y");
    private static final Ps p272 = new Ps("z");
    private static final Ps p273 = new Ps("c");
    private static final Ps p274 = new Ps("e");
    private static final Ps p275 = new Ps("o");
    private static final Ps p276 = new Ps("h");
    private static final Ps p277 = new Ps("y");
    private static final Ps p278 = new Ps("r0");
    private static final Ps p279 = new Ps("r0");
    private static final Ps p280 = new Ps("r1");
    private static final Ps p281 = new Ps("r1");
    private static final Ps p282 = new Ps("r0");
    private static final Ps p283 = new Ps("r0");
    private static final Ps p284 = new Ps("r1");
    private static final Ps p285 = new Ps("r1");
    private static final Ps p286 = new Ps("c");
    private static final Ps p287 = new Ps("e");
    private static final Ps p288 = new Ps("o");
    private static final Ps p289 = new Ps("dir");
    private static final Ps p290 = new Ps("P");
    private static final Ps p291 = new Ps("P");
    private static final Ps p292 = new Ps("dor");
    private static final Ps p293 = new Ps("cai");
    private static final Ps p294 = new Ps("encolhe");
    private static final Ps p295 = new Ps("treme");
    private static final Ps p296 = new Ps("sem");
    private static final Ps p297 = new Ps("t");
    private static final Ps p298 = new Ps("ar");
    private static final Ps p299 = new Ps("ar");
    private static final Ps p300 = new Ps("lean");
    private static final Ps p301 = new Ps("cy");
    private static final Ps p302 = new Ps("bra");
    private static final Ps p303 = new Ps("bra");
    private static final Ps p304 = new Ps("lado");
    private static final Forma F0 = Forma.de("nf", "n", "m");
    private static final Forma F1 = Forma.de("position", "aN", "aQ");
    private static final Forma F2 = Forma.de("vertexShader", "fragmentShader", "side");
    private static final Forma F3 = Forma.de("bor", "carga");
    private static final Forma F4 = Forma.de("iA", "iB", "iC", "iD");
    private static final Forma F5 = Forma.de("iA", "iB", "iC");
    private static final Forma F6 = Forma.de("value");
    private static final Forma F7 = Forma.de("iA", "iB");
    private static final Forma F8 = Forma.de("uK", "uFim", "uCe");
    private static final Forma F9 = Forma.de("vertexShader", "fragmentShader", "uniforms", "side");
    private static final Forma F10 = Forma.de("uCe", "uRa", "uCh", "uInc", "uGi", "uVel", "uForca", "uSem", "uLag");
    private static final Forma F11 = Forma.de("side");
    private static final Forma F12 = Forma.de("uCe", "uRa", "uAlt2", "uSem", "uFase", "uForca", "uMorre");
    private static final Forma F13 = Forma.de("uDe", "uTam", "uKt", "uAbre", "uTreme2", "uDz");
    private static final Forma F14 = Forma.de("length");
    private static final Forma F15 = Forma.de("VE");
    private static final Forma F16 = Forma.de("CAPA");
    private static final Forma F17 = Forma.de("uCe", "uNo");
    private static final Forma F18 = Forma.de("vertexShader", "fragmentShader", "uniforms");
    private static final Forma F19 = Forma.de("uCe", "uRa", "uAlt2", "uK", "uDur", "uSem", "uGiro", "uTom", "uForca");
    private static final Forma F20 = Forma.de("ra", "la");
    private static final Forma F21 = Forma.de("Corpo", "membro", "voxels", "malhaV", "Punho", "Ondas", "Riscos", "Rodas", "Folhas", "Helice", "Funil", "Chapa", "Bolas", "Fenda", "anelG", "aparelho", "Jorro", "mostra", "pt", "ombro", "pulso", "mao", "lado", "frente", "PE", "gente");
    private static final Forma F22 = Forma.de("uCarga", "uBor");
    private static final Forma F23 = Forma.de("x", "y", "z", "c", "e");
    private static final Forma F24 = Forma.de("x", "y", "z", "c");
    private static final Forma F25 = Forma.de("p", "r", "s", "te", "q");
    private static final Forma F26 = Forma.de("L", "x");
    private static final Forma F27 = Forma.de("x", "y", "z", "c", "e", "o");
    private static final Forma F28 = Forma.de("carga");
    Jo Z_1199;
    Jo M0_1200;
    double TAU_1202 = Double.NaN;
    Object Lista_1208;
    double S_1224 = Double.NaN;
    Classe Corpo_1225;
    Classe Punho_1359;
    Classe Ondas_1371;
    Classe Riscos_1379;
    Classe Rodas_1386;
    Classe Folhas_1393;
    Classe Helice_1404;
    Classe Funil_1409;
    Classe Chapa_1414;
    Classe Bolas_1433;
    Classe Fenda_1444;
    Classe Jorro_1495;
    Arr PART_1503;
    Jo PE_1529;

    void liga(Tudo t) {
        m_golpes_glsl = t.golpes_glsl;
        m_golpes_pecas = t.golpes_pecas;
        m_palco = t.palco;
        m_cena = t.cena;
        m_fx = t.fx;
        m_comum = t.comum;
    }
    void inicia() {
        inicio0();
        inicio1();
        inicio2();
        inicio3();
        inicio4();
    }

    private static final class Q3198 {
        Object eu_;
        Object fios_1240;
        double n_1241;
        double m_1242;
        Jo A_1243;
        double W_1244;
        V3 X_1245;
        V3 Y_1246;
        V3 d_1247;
    }

    private static final class Q3202 {
        Object eu_;
        Arr V_1333;
        Object ra_1334;
        Arr FA_1339;
        Arr SO_1340;
        Arr PR_1341;
    }

    private static final class Q3240 {
        Object eu_;
        double N_1457;
        Object f_1458;
        Arr Po_1459;
        Arr No_1460;
        Arr Co_1461;
        Arr Eo_1462;
        Arr I_1463;
        Geo g_1481;
    }

    Mesh malhaV_3201(Jo P_1327, Geo g_1328, Object o_1329p) {
double dt0;
Object Ot1 = null;
final Jo o_1329 = o_1329p == null ? (new Jo()) : ((Jo) (o_1329p));
final Jo q_1330 = new Jo(F22, new Jo(F6, (Object) (!Double.isNaN((dt0 = p243.d(o_1329))) ? dt0 : 0.3)), new Jo(F6, (Object) (Js.b((Ot1 = p244.g(o_1329))) ? (Js.n(Ot1)) : 0.)));
final Mesh m_1331 = this.m_palco.bota_3116(g_1328, this.m_fx.mat_3093(new Jo(F9, (String) (p245.g(this.Z_1199)), (String) (p246.g(this.Z_1199)), q_1330, (Object) (Tc.DoubleSide))), (Object) (0.), (Object) null);
Js.nada((Jo) (p247.p(m_1331, q_1330)));
return m_1331;
    }

    Geo punhoG_3202() {
final Q3202 q3202 = new Q3202();
q3202.eu_ = null;
Object Ot0 = null;
this.punhoG_3202_1(q3202);
return (Geo) (this.punhoG_3202_2(q3202));
    }

    Jo membro_3238(V3 a_1282, V3 b_1283, Object o_1284p) {
double dt0;
Object Ot1 = null;
double dt2;
Object Ot3 = null;
Object Ot4 = null;
Object Ot5 = null;
Object Ot6 = null;
final Jo o_1284 = o_1284p == null ? (new Jo()) : ((Jo) (o_1284p));
final double n_1285 = Js.b((dt0 = p249.d(o_1284))) ? dt0 : 40.;
final Arr L_1286 = new Arr();
final double D_1287 = a_1282.distanceTo(b_1283);
final double le_1288 = (Js.n((Js.b((Ot1 = p250.g(o_1284))) ? Ot1 : ((Object) (8.))))) * this.m_cena.S_376;
final double est_1289 = D_1287 / le_1288;
final double te_1290 = !Double.isNaN((dt2 = p251.d(o_1284))) ? dt2 : (this.m_palco.cl_3101((est_1289 - 1.15) / 5., (Object) null, (Object) null));
final Object r0_1291 = Js.b((Ot3 = p252.g(o_1284))) ? Ot3 : ((Object) (2. * this.m_cena.S_376));
final double af_1292 = (Ot4 = p253.g(o_1284)) != null ? (Js.n(Ot4)) : (this.m_palco.cl_3101(1. / (Math.sqrt(Math.max(1., est_1289))), (Object) (0.4), (Object) (1.)));
{
double i_1293 = 0.;
for (; (i_1293 < n_1285); i_1293 = i_1293 + 1.) {
final double u_1294 = i_1293 / (n_1285 - 1.);
final Object p_1295 = (Js.b(p255.g(o_1284))) ? (p254.c(o_1284, (Object) (u_1294))) : ((a_1282.clone()).lerp(b_1283, u_1294));
if ((Js.b(p256.g(o_1284)))) {
Js.nada((V3) (p257.c(p_1295, (V3) (p258.c(o_1284, (Object) (u_1294))))));
}
final double pt_1296 = ((Js.exp((-u_1294) * (3. + D_1287))) * 0.9) + ((Js.exp((-(1. - u_1294)) * ((3. + (D_1287 * 0.6))))) * 1.);
final double r_1297 = ((Js.n(r0_1291)) * (this.m_palco.mx_3102(af_1292, 1., Math.min(1., pt_1296)))) * (((Js.b(p260.g(o_1284))) ? (Js.n(p259.c(o_1284, (Object) (u_1294)))) : 1.));
L_1286.push(new Jo(F25, p_1295, (Object) (r_1297), (Object) (this.m_palco.mx_3102(Js.n(Js.b((Ot5 = p261.g(o_1284))) ? Ot5 : ((Object) (0.))), Js.n((Ot6 = p262.g(o_1284)) != null ? Ot6 : ((Object) (8.))), u_1294)), (Object) (te_1290 * ((1. - (0.5 * pt_1296)))), (Object) (1. - (te_1290 * 0.8))));
}
}
return new Jo(F26, L_1286, (V3) (p263.g(o_1284)));
    }

    Geo voxels_3239(Arr V_1299, Object e_1300p) {
Object Ot0 = null;
Object Ot1 = null;
final double e_1300 = e_1300p == null ? 1. : (Js.n(e_1300p));
final Tudo.LS_d_d_d k_1301 = (x_1302, y_1303, z_1304) -> {
return (((Js.s(x_1302) + (",")) + Js.s(y_1303)) + (",")) + Js.s(z_1304);
};
final Mapa H_1305 = new Mapa(V_1299.map(((Fn) (eu3441, a3441) -> {
final Object b_1306 = Js.arg(a3441, 0);
return new Arr(k_1301.c(p264.d(b_1306), p265.d(b_1306), p266.d(b_1306)), b_1306);
})));
final Arr Po_1307 = new Arr();
final Arr No_1308 = new Arr();
final Arr Co_1309 = new Arr();
final Arr Eo_1310 = new Arr();
final Arr I_1311 = new Arr();
{
final Arr l3780 = V_1299;
for (int i3780 = 0; i3780 < l3780.n; i3780++) {
final Jo b_1312 = (Jo) (l3780.a[i3780]);
{
final Arr l3781 = new Arr(new Arr((Object) (1.), (Object) (0.), (Object) (0.)), new Arr((Object) (-1.), (Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (1.), (Object) (0.)), new Arr((Object) (0.), (Object) (-1.), (Object) (0.)), new Arr((Object) (0.), (Object) (0.), (Object) (1.)), new Arr((Object) (0.), (Object) (0.), (Object) (-1.)));
for (int i3781 = 0; i3781 < l3781.n; i3781++) {
final Arr n_1313 = (Arr) (l3781.a[i3781]);
if ((H_1305.has(k_1301.c((p267.d(b_1312)) + (Js.n(n_1313.get(0.))), (p268.d(b_1312)) + (Js.n(n_1313.get(1.))), (p269.d(b_1312)) + (Js.n(n_1313.get(2.))))))) {
continue;
}
final double i_1314 = n_1313.findIndex(((Fn) (eu3444, a3444) -> {
final Object q_1315 = Js.arg(a3444, 0);
return q_1315;
}));
final double u_1316 = (i_1314 + 1.) % 3.;
final double w_1317 = (i_1314 + 2.) % 3.;
final double s_1318 = Js.n(n_1313.get(i_1314));
final double q_1319 = ((double) Po_1307.n) / 3.;
{
final Arr l3782 = (s_1318 > 0.) ? (new Arr(new Arr((Object) (0.), (Object) (0.)), new Arr((Object) (1.), (Object) (0.)), new Arr((Object) (1.), (Object) (1.)), new Arr((Object) (0.), (Object) (1.)))) : (new Arr(new Arr((Object) (0.), (Object) (0.)), new Arr((Object) (0.), (Object) (1.)), new Arr((Object) (1.), (Object) (1.)), new Arr((Object) (1.), (Object) (0.))));
for (int i3782 = 0; i3782 < l3782.n; i3782++) {
final Object d3783 = l3782.a[i3782];
final double A_1320 = Js.n(Js.get(d3783, 0.));
final double B_1321 = Js.n(Js.get(d3783, 1.));
final Arr p_1322 = new Arr((Object) (p270.d(b_1312)), (Object) (p271.d(b_1312)), (Object) (p272.d(b_1312)));
if ((s_1318 > 0.)) {
p_1322.put(i_1314, Js.soma(Js.get(p_1322, i_1314), (Object) (1.)));
}
p_1322.put(u_1316, Js.soma(Js.get(p_1322, u_1316), (Object) (A_1320)));
p_1322.put(w_1317, Js.soma(Js.get(p_1322, w_1317), (Object) (B_1321)));
Po_1307.push(Js.junta(Js.esp(p_1322.map(((Fn) (eu3447, a3447) -> {
final Object x_1323 = Js.arg(a3447, 0);
return (Object) ((Js.n(x_1323)) * e_1300);
})))));
No_1308.push(Js.junta(Js.esp(n_1313)));
Co_1309.push(Js.junta(Js.esp(((Arr) (p273.g(b_1312))).map(((Fn) (eu3448, a3448) -> {
final Object x_1324 = Js.arg(a3448, 0);
return (Object) ((Js.n(x_1324)) / 255.);
})))));
Eo_1310.push((Object) (Js.b((Ot0 = p274.g(b_1312))) ? (Js.n(Ot0)) : 0.), (Object) (Js.b((Ot1 = p275.g(b_1312))) ? (Js.n(Ot1)) : 0.));
}
}
I_1311.push((Object) (q_1319), (Object) (q_1319 + 1.), (Object) (q_1319 + 2.), (Object) (q_1319), (Object) (q_1319 + 2.), (Object) (q_1319 + 3.));
}
}
}
}
final Geo g_1325 = new Geo();
g_1325.setAttribute("position", At.f32(Po_1307, 3.));
g_1325.setAttribute("normal", At.f32(No_1308, 3.));
g_1325.setAttribute("aC", At.f32(Co_1309, 3.));
g_1325.setAttribute("aE", At.f32(Eo_1310, 2.));
g_1325.setIndex(I_1311);
return g_1325;
    }

    Geo anelG_3240(double N_1457p, Object f_1458p) {
final Q3240 q3240 = new Q3240();
q3240.eu_ = null;
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
q3240.N_1457 = N_1457p;
q3240.f_1458 = f_1458p;
this.anelG_3240_1(q3240);
return (Geo) (this.anelG_3240_2(q3240));
    }

    Arr aparelho_3241(Jo P_1483) {
return (new Arr((Object) (0.), (Object) (1.), (Object) (2.), (Object) (3.), (Object) (4.), (Object) (5.), (Object) (6.), (Object) (7.))).map(((Fn) (eu3454, a3454) -> {
final Object i_1484 = Js.arg(a3454, 0);
final Arr s_1485 = new Arr((Object) ((Js.b((double) (Js.i32((Js.n(i_1484))) & Js.i32(1.)))) ? 1. : (-1.)), (Object) ((Js.b((double) (Js.i32((Js.n(i_1484))) & Js.i32(2.)))) ? 1. : (-1.)), (Object) ((Js.b((double) (Js.i32((Js.n(i_1484))) & Js.i32(4.)))) ? 1. : (-1.)));
final Arr V_1486 = new Arr();
{
double x_1487 = 0.;
for (; (x_1487 < 5.); x_1487 = x_1487 + 1.) {
{
double y_1488 = 0.;
for (; (y_1488 < 5.); y_1488 = y_1488 + 1.) {
{
double z_1489 = 0.;
for (; (z_1489 < 5.); z_1489 = z_1489 + 1.) {
final double fo_1490 = ((Js.n((x_1487 == 4.))) + (Js.n((y_1488 == 4.)))) + (Js.n((z_1489 == 4.)));
final double de_1491 = ((Js.n((x_1487 == 0.))) + (Js.n((y_1488 == 0.)))) + (Js.n((z_1489 == 0.)));
if ((!((Js.b(fo_1490))) && !((Js.b(de_1491))))) {
continue;
}
if ((((x_1487 + y_1488) + z_1489) > 11.)) {
continue;
}
Arr c_1492 = new Arr((Object) (70.), (Object) (78.), (Object) (102.));
double e_1493 = 0.;
if ((fo_1490 >= 2.)) {
c_1492 = new Arr((Object) (226.), (Object) (234.), (Object) (248.));
} else {
if (((fo_1490 == 1.) && (de_1491 >= 1.))) {
c_1492 = new Arr((Object) (40.), (Object) (190.), (Object) (255.));
e_1493 = 1.;
} else {
if ((((fo_1490 == 1.) && (((x_1487 == 2.) || (y_1488 == 2.)) || (z_1489 == 2.))) && (((((x_1487 * y_1488) * z_1489)) % 2.) == 0.))) {
c_1492 = new Arr((Object) (30.), (Object) (34.), (Object) (52.));
} else {
if (!((Js.b(fo_1490)))) {
c_1492 = new Arr((Object) (90.), (Object) (40.), (Object) (200.));
e_1493 = 0.8;
}
}
}
}
V_1486.push(new Jo(F27, (Object) (((Js.n(s_1485.get(0.))) > 0.) ? x_1487 : ((-1.) - x_1487)), (Object) (((Js.n(s_1485.get(1.))) > 0.) ? y_1488 : ((-1.) - y_1488)), (Object) (((Js.n(s_1485.get(2.))) > 0.) ? z_1489 : ((-1.) - z_1489)), c_1492, (Object) (e_1493), (Object) (!((Js.b(fo_1490))) ? 1. : 0.)));
}
}
}
}
}
}
final Mesh m_1494 = this.malhaV_3201(P_1483, this.voxels_3239(V_1486, (Object) (0.034)), new Jo(F28, (Object) (0.8)));
m_1494.visible = false;
Js.nada((V3) (p289.p(m_1494, ((V3) (((Fn) (e_, a_) -> this.m_golpes_pecas.v_3152(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))).c(null, Js.junta(Js.esp(s_1485))))).normalize())));
return m_1494;
}));
    }

    Object mostra_3242(Jo b_1505, Object fora_1506p) {
final Arr fora_1506 = fora_1506p == null ? (new Arr()) : ((Arr) (fora_1506p));
return this.PART_1503.forEach(((Fn) (eu3455, a3455) -> {
final Object k_1507 = Js.arg(a3455, 0);
if ((Js.eq(k_1507, "head"))) {
return null;
}
Js.nada(((O3) (Js.get((Jo) (p290.g(b_1505)), k_1507))).visible = !((fora_1506.includes(k_1507))));
return null;
}));
    }

    V3 pt_3243(Jo b_1509, String k_1510, double x_1511, double y_1512, double z_1513) {
return ((O3) (Js.get((Jo) (p291.g(b_1509)), k_1510))).localToWorld(this.m_golpes_pecas.v_3152(x_1511, y_1512, z_1513));
    }

    V3 ombro_3244(Jo b_1515, double l_1516) {
return this.pt_3243(b_1515, (l_1516 > 0.) ? ("armL") : ("armR"), l_1516, 1.9, 0.);
    }

    V3 pulso_3245(Jo b_1518, double l_1519) {
return this.pt_3243(b_1518, (l_1519 > 0.) ? ("armL") : ("armR"), l_1519, -6., 0.);
    }

    V3 mao_3246(Jo b_1521, double l_1522) {
return this.pt_3243(b_1521, (l_1522 > 0.) ? ("armL") : ("armR"), l_1522, -10., 0.);
    }

    V3 lado_3247(Jo b_1524, Object k_1525p) {
final String k_1525 = k_1525p == null ? ("body") : ((String) (k_1525p));
return ((this.pt_3243(b_1524, k_1525, 1., 0., 0.)).sub(this.pt_3243(b_1524, k_1525, 0., 0., 0.))).normalize();
    }

    V3 frente_3248(Object b_1527, Object k_1528p) {
final String k_1528 = k_1528p == null ? ("body") : ((String) (k_1528p));
return ((this.pt_3243((Jo) (b_1527), k_1528, 0., 0., 1.)).sub(this.pt_3243((Jo) (b_1527), k_1528, 0., 0., 0.))).normalize();
    }

    Object gente_3249(Jo P_1531, Jo b_1532, double x_1533, double y_1534, double z_1535, double yaw_1536, Object o_1537p) {
Object Ot0 = null;
Object Ot1 = null;
Object Ot2 = null;
Object Ot3 = null;
Object Ot4 = null;
Object Ot5 = null;
Object Ot6 = null;
Object Ot7 = null;
Object Ot8 = null;
Object Ot9 = null;
Object Ot10 = null;
Object Ot11 = null;
final Jo o_1537 = o_1537p == null ? (new Jo()) : ((Jo) (o_1537p));
final double k_1538 = Js.b((Ot0 = p292.g(o_1537))) ? (Js.n(Ot0)) : 0.;
final Object c_1539 = Js.b((Ot1 = p293.g(o_1537))) ? Ot1 : ((Object) (0.));
final double e_1540 = Js.b((Ot2 = p294.g(o_1537))) ? (Js.n(Ot2)) : 0.;
final double tr_1541 = Js.b((Ot3 = p295.g(o_1537))) ? (Js.n(Ot3)) : 0.;
final double n_1542 = Js.b((Ot4 = p296.g(o_1537))) ? (Js.n(Ot4)) : 0.;
final double t_1543 = p297.d(this.m_palco.estado_563);
final Tudo.Ld_d_d w_1544 = (a_1545, f_1546) -> {
return tr_1541 * (Js.sin(((t_1543 * a_1545) + f_1546) + n_1542));
};
this.m_palco.pose_3110(b_1532, this.m_palco.um_3111(new Jo().copiaDe(this.m_comum.BASE_284).com("hip", new Arr((Object) (0.), (Object) ((this.m_palco.mx_3102(11.8 - (1.2 * k_1538), 7.6, e_1540)) + (0.2 * (w_1544.c(83., 1.)))), (Object) (0.))).com("fr", new Arr((Object) (-2.6), (Object) ((5. * ((Js.b((Ot5 = p298.g(o_1537))) ? (Js.n(Ot5)) : 0.))) + (2. * e_1540)), (Object) (((-2.) - (3. * k_1538)) + (5. * e_1540)))).com("fl", new Arr((Object) (2.6), (Object) ((6.5 * ((Js.b((Ot6 = p299.g(o_1537))) ? (Js.n(Ot6)) : 0.))) + (3. * e_1540)), (Object) ((2.4 + (2. * k_1538)) + (4. * e_1540)))).com("lean", (Object) ((((Js.b((Ot7 = p300.g(o_1537))) ? (Js.n(Ot7)) : 0.)) + (44. * e_1540)) + (3. * (w_1544.c(71., 0.))))).com("cy", (Object) (Js.b((Ot8 = p301.g(o_1537))) ? (Js.n(Ot8)) : 0.)).com("ra", new Arr((Object) ((this.m_palco.mx_3102(28., 14., e_1540)) + (5. * (w_1544.c(67., 2.)))), (Object) ((this.m_palco.mx_3102((-80.) + (92. * k_1538), 24., e_1540)) + ((Js.b((Ot9 = p302.g(o_1537))) ? (Js.n(Ot9)) : 0.))))).com("la", new Arr((Object) ((this.m_palco.mx_3102(-28., -14., e_1540)) + (5. * (w_1544.c(73., 4.)))), (Object) ((this.m_palco.mx_3102((-80.) + (84. * k_1538), 30., e_1540)) + ((Js.b((Ot10 = p303.g(o_1537))) ? (Js.n(Ot10)) : 0.))))).com("hp", (Object) (((((-26.) * k_1538) * (((Ot11 = p304.g(o_1537)) != null ? (Js.n(Ot11)) : 1.))) + (40. * e_1540)) + (3. * (w_1544.c(79., 3.)))))));
this.m_palco.poe_3109(b_1532, x_1533 + (0.015 * (w_1544.c(91., 0.))), y_1534, z_1535, yaw_1536);
return null;
    }

    private Object em_3198_1(final Q3198 q3198) {

q3198.fios_1240 = (Arr) (p22.c((Js.b(q3198.fios_1240) ? q3198.fios_1240 : (new Arr())), ((Fn) (e_, a_) -> (Object) Js.b(a_[0]))));
Js.nada(((Mesh) (p23.g(q3198.eu_))).visible = (Js.tam(q3198.fios_1240)) > 0.);
if (!((Js.b(Js.tam(q3198.fios_1240))))) {
return null;
}
q3198.n_1241 = Js.n(p24.g(q3198.eu_));
q3198.m_1242 = Js.n(p25.g(q3198.eu_));
q3198.A_1243 = (Jo) (p26.g(q3198.eu_));
q3198.W_1244 = q3198.n_1241 + 2.;
q3198.X_1245 = this.m_golpes_pecas.v_3152(0., 0., 0.);
q3198.Y_1246 = this.m_golpes_pecas.v_3152(0., 0., 0.);
q3198.d_1247 = this.m_golpes_pecas.v_3152(0., 0., 0.);
Js.nada(((Geo) (p27.g(q3198.eu_))).setDrawRange(0., (((Js.tam(q3198.fios_1240)) * (q3198.W_1244 - 1.)) * q3198.m_1242) * 6.));
return Js.SEGUE;
    }

    private Object em_3198_2(final Q3198 q3198) {

p28.c(q3198.fios_1240, ((Fn) (eu3199, a3199) -> {
Object Ot0 = null;
double dt1;
Object Ot2 = null;
Object Ot3 = null;
Object Ot4 = null;
double dt5;
double dt6;
Object Ot7 = null;
final Object F_1248 = Js.arg(a3199, 0);
final Object f_1249 = Js.arg(a3199, 1);
final Arr L_1250 = (Arr) (p29.g(F_1248));
final double N_1251 = (double) L_1250.n;
final V3 ux_1252 = ((((Ot0 = (V3) (p30.g(F_1248)))) != null ? ((V3) (Ot0)) : ((V3) ((this.m_golpes_pecas.eixos_3181(((((V3) (p31.g((Jo) (L_1250.get(Math.min(1., N_1251 - 1.)))))).clone()).sub((V3) (p32.g((Jo) (L_1250.get(0.)))))).normalize())).get(0.))))).clone();
double k_1253 = ((Js.n(f_1249)) * q3198.W_1244) * (q3198.m_1242 + 1.);
{
double w_1254 = 0.;
for (; (w_1254 < q3198.W_1244); w_1254 = w_1254 + 1.) {
final boolean cap_1255 = (w_1254 == 0.) || (w_1254 == (q3198.W_1244 - 1.));
final double i_1256 = this.m_palco.cl_3101(w_1254 - 1., (Object) (0.), (Object) (N_1251 - 1.));
final Jo o_1257 = (Jo) (L_1250.get(i_1256));
final V3 a_1258 = (V3) (p33.g((Jo) (L_1250.get(Math.max(0., i_1256 - 1.)))));
final V3 b_1259 = (V3) (p34.g((Jo) (L_1250.get(Math.min(N_1251 - 1., i_1256 + 1.)))));
Js.nada((q3198.d_1247.copy(b_1259)).sub(a_1258));
if (((q3198.d_1247.lengthSq()) < (1e-9))) {
q3198.d_1247.set(0., -1., 0.);
}
q3198.d_1247.normalize();
Js.nada((q3198.X_1245.copy(ux_1252)).addScaledVector(q3198.d_1247, -(ux_1252.dot(q3198.d_1247))));
if (((q3198.X_1245.lengthSq()) < 0.000001)) {
q3198.X_1245.copy((this.m_golpes_pecas.eixos_3181(q3198.d_1247)).get(0.));
}
q3198.X_1245.normalize();
ux_1252.copy(q3198.X_1245);
q3198.Y_1246.crossVectors(q3198.d_1247, q3198.X_1245);
final double e_1260 = this.m_palco.mx_3102(2., 9., Js.n((Ot2 = !Double.isNaN((dt1 = p35.d(o_1257))) ? ((Object) (dt1)) : (p36.g(F_1248))) != null ? Ot2 : ((Object) (0.))));
final double ra_1261 = p37.d(o_1257);
final double rb_1262 = (Ot3 = p38.g(o_1257)) != null ? (Js.n(Ot3)) : ra_1261;
final double gi_1263 = Js.b((Ot4 = p39.g(o_1257))) ? (Js.n(Ot4)) : 0.;
{
double j_1264 = 0.;
for (; (j_1264 <= q3198.m_1242); Js.nada((j_1264 = j_1264 + 1.) - 1), Js.nada((k_1253 = k_1253 + 1.) - 1)) {
final double an_1265 = ((j_1264 / q3198.m_1242) * this.m_golpes_pecas.TAU_976) + (Math.PI / 4.);
final double c0_1266 = Js.cos(an_1265);
final double s0_1267 = Js.sin(an_1265);
final double h_1268 = Js.pow((((Js.pow((Math.abs(c0_1266)), e_1260)) + (Js.pow((Math.abs(s0_1267)), e_1260)))), (((-1.) / e_1260)));
final double px_1269 = (c0_1266 * h_1268) * ra_1261;
final double py_1270 = (s0_1267 * h_1268) * rb_1262;
double nx_1271 = ((Js.sign(c0_1266)) * (Js.pow((Math.abs(c0_1266 * h_1268)), (e_1260 - 1.)))) / ra_1261;
double ny_1272 = ((Js.sign(s0_1267)) * (Js.pow((Math.abs(s0_1267 * h_1268)), (e_1260 - 1.)))) / rb_1262;
final double nl_1273 = Js.b((dt5 = Js.hypot(nx_1271, ny_1272))) ? dt5 : 1.;
nx_1271 = nx_1271 / nl_1273;
ny_1272 = ny_1272 / nl_1273;
final double cg_1274 = Js.cos(gi_1263);
final double sg_1275 = Js.sin(gi_1263);
final double qx_1276 = (px_1269 * cg_1274) - (py_1270 * sg_1275);
final double qy_1277 = (px_1269 * sg_1275) + (py_1270 * cg_1274);
final double mx__1278 = (nx_1271 * cg_1274) - (ny_1272 * sg_1275);
final double my_1279 = (nx_1271 * sg_1275) + (ny_1272 * cg_1274);
final double z_1280 = cap_1255 ? 0. : 1.;
Js.nada((((At) (p40.g(q3198.A_1243))).array).set(new Arr((Object) ((((V3) (p41.g(o_1257))).x) + ((((q3198.X_1245.x * qx_1276) + (q3198.Y_1246.x * qy_1277))) * z_1280)), (Object) ((((V3) (p42.g(o_1257))).y) + ((((q3198.X_1245.y * qx_1276) + (q3198.Y_1246.y * qy_1277))) * z_1280)), (Object) ((((V3) (p43.g(o_1257))).z) + ((((q3198.X_1245.z * qx_1276) + (q3198.Y_1246.z * qy_1277))) * z_1280))), k_1253 * 3.));
Js.nada((((At) (p44.g(q3198.A_1243))).array).set(cap_1255 ? (new Arr((Object) (q3198.d_1247.x * (((Js.b(w_1254)) ? 1. : (-1.)))), (Object) (q3198.d_1247.y * (((Js.b(w_1254)) ? 1. : (-1.)))), (Object) (q3198.d_1247.z * (((Js.b(w_1254)) ? 1. : (-1.)))))) : (new Arr((Object) ((q3198.X_1245.x * mx__1278) + (q3198.Y_1246.x * my_1279)), (Object) ((q3198.X_1245.y * mx__1278) + (q3198.Y_1246.y * my_1279)), (Object) ((q3198.X_1245.z * mx__1278) + (q3198.Y_1246.z * my_1279)))), k_1253 * 3.));
Js.nada((((At) (p45.g(q3198.A_1243))).array).set(new Arr((Object) (p46.d(o_1257)), (Object) (j_1264 / q3198.m_1242), (Object) (Js.b((dt6 = p47.d(o_1257))) ? dt6 : 0.), (Object) (Js.b((Ot7 = p48.g(F_1248))) ? (Js.n(Ot7)) : 0.)), k_1253 * 4.));
}
}
}
}
return null;
}));
return Js.SEGUE;
    }

    private Object em_3198_3(final Q3198 q3198) {

Js.nada(((At) (p49.g(q3198.A_1243))).needsUpdate = ((At) (p50.g(q3198.A_1243))).needsUpdate = ((At) (p51.g(q3198.A_1243))).needsUpdate = true);
return Js.SEGUE;
    }

    private Object punhoG_3202_1(final Q3202 q3202) {
Object Ot0 = null;
q3202.V_1333 = new Arr();
q3202.ra_1334 = Js.b((Ot0 = p248.g(this.M0_1200))) ? Ot0 : ((((Fn) (eu3437, a3437) -> {
final Object x_1335 = Js.arg(a3437, 0);
final Object y_1336 = Js.arg(a3437, 1);
final Object z_1337 = Js.arg(a3437, 2);
final double s_1338 = (Js.sin((((Js.n(x_1335)) * 12.9) + ((Js.n(y_1336)) * 78.2)) + ((Js.n(z_1337)) * 37.7))) * 43758.5;
return (Object) (s_1338 - (Math.floor(s_1338)));
})));
q3202.FA_1339 = new Arr((Object) (222.), (Object) (229.), (Object) (242.));
q3202.SO_1340 = new Arr((Object) (150.), (Object) (162.), (Object) (190.));
q3202.PR_1341 = new Arr((Object) (24.), (Object) (27.), (Object) (44.));
{
double x_1342 = 0.;
for (; (x_1342 < 12.); x_1342 = x_1342 + 1.) {
{
double y_1343 = 0.;
for (; (y_1343 < 13.); y_1343 = y_1343 + 1.) {
{
double z_1344 = 0.;
for (; (z_1344 < 12.); z_1344 = z_1344 + 1.) {
final double cx_1345 = Math.min(x_1342, 11. - x_1342);
final double cz_1346 = Math.min(z_1344, 11. - z_1344);
final boolean alto_1347 = y_1343 > 6.;
if (((cx_1345 + cz_1346) < 1.)) {
continue;
}
if (((y_1343 == 12.) && ((cx_1345 < 1.) || (cz_1346 < 1.)))) {
continue;
}
if (((y_1343 == 12.) && (((x_1342 % 3.) == 2.) || (z_1344 > 9.)))) {
continue;
}
if (((alto_1347 && (z_1344 == 11.)) && ((x_1342 % 3.) == 2.))) {
continue;
}
if ((((alto_1347 && (z_1344 == 0.)) && ((x_1342 % 3.) == 2.)) && (y_1343 > 9.))) {
continue;
}
final boolean dedo_1348 = (alto_1347 && (((z_1344 > 8.) || (y_1343 > 10.)))) && ((x_1342 % 3.) == 2.);
final boolean pulso_1349 = y_1343 < 2.;
final boolean tira_1350 = ((((((y_1343 + (((double) (Js.i32(x_1342) >> Js.i32(1.))))) + (((double) (Js.i32(z_1344) >> Js.i32(2.)))))) % 5.)) == 0.) && (!(alto_1347));
final double k_1351 = 0.93 + (0.11 * (Js.n(Js.ch(q3202.ra_1334, (Object) (x_1342), (Object) (y_1343), (Object) (z_1344)))));
Arr c_1352 = pulso_1349 ? q3202.PR_1341 : (dedo_1348 ? q3202.SO_1340 : (tira_1350 ? q3202.SO_1340 : q3202.FA_1339));
double e_1353 = 0.;
if ((((((y_1343 == 11.) && (z_1344 > 2.)) && (z_1344 < 9.)) && ((x_1342 % 3.) == 0.)) && (x_1342 > 0.))) {
c_1352 = new Arr((Object) (60.), (Object) (200.), (Object) (255.));
e_1353 = 0.;
}
q3202.V_1333.push(new Jo(F23, (Object) (x_1342 - 6.), (Object) (y_1343), (Object) (z_1344 - 6.), c_1352.map(((Fn) (eu3438, a3438) -> {
final Object q_1354 = Js.arg(a3438, 0);
return (Object) (Math.min(255., (Js.n(q_1354)) * k_1351));
})), (Object) (e_1353)));
}
}
}
}
}
}
return Js.SEGUE;
    }

    private Object punhoG_3202_2(final Q3202 q3202) {

{
double x_1355 = 1.;
for (; (x_1355 < 9.); x_1355 = x_1355 + 1.) {
{
double y_1356 = 5.;
for (; (y_1356 < 8.); y_1356 = y_1356 + 1.) {
{
double z_1357 = 12.;
for (; (z_1357 < 14.); z_1357 = z_1357 + 1.) {
if (!(((z_1357 == 13.) && ((x_1355 < 2.) || (y_1356 == 5.))))) {
q3202.V_1333.push(new Jo(F24, (Object) (x_1355 - 6.), (Object) (y_1356), (Object) (z_1357 - 6.), (((x_1355 == 8.) ? q3202.SO_1340 : q3202.FA_1339)).map(((Fn) (eu3439, a3439) -> {
final Object q_1358 = Js.arg(a3439, 0);
return (Object) ((Js.n(q_1358)) * 0.97);
}))));
}
}
}
}
}
}
}
return (Object) (this.voxels_3239(q3202.V_1333, (Object) ((4. / 12.) * this.m_cena.S_376)));

    }

    private Object anelG_3240_1(final Q3240 q3240) {
Object Ot0 = null; Object Ot1 = null; Object Ot2 = null; Object Ot3 = null;
q3240.Po_1459 = new Arr();
q3240.No_1460 = new Arr();
q3240.Co_1461 = new Arr();
q3240.Eo_1462 = new Arr();
q3240.I_1463 = new Arr();
{
double i_1464 = 0.;
for (; (i_1464 < q3240.N_1457); i_1464 = i_1464 + 1.) {
{
final Arr l3784 = (new Arr()).concat(((Ot0 = (Arr) (Js.ch(q3240.f_1458, (Object) (i_1464))))) != null ? ((Arr) (Ot0)) : (new Arr()));
for (int i3784 = 0; i3784 < l3784.n; i3784++) {
final Jo b_1465 = (Jo) (l3784.a[i3784]);
final double a0_1466 = ((i_1464 + 0.03) / q3240.N_1457) * this.m_golpes_pecas.TAU_976;
final double a1_1467 = ((i_1464 + 0.97) / q3240.N_1457) * this.m_golpes_pecas.TAU_976;
final Tudo.LArr_d_d_d p_1468 = (a_1469, r_1470, y_1471) -> {
return new Arr((Object) ((Js.cos(a_1469)) * r_1470), (Object) (y_1471), (Object) ((Js.sin(a_1469)) * r_1470));
};
final double h_1472 = (p276.d(b_1465)) / 2.;
final Object y_1473 = Js.b((Ot1 = p277.g(b_1465))) ? Ot1 : ((Object) (0.));
final Arr V_1474 = new Arr(p_1468.c(a0_1466, p278.d(b_1465), (Js.n(y_1473)) - h_1472), p_1468.c(a1_1467, p279.d(b_1465), (Js.n(y_1473)) - h_1472), p_1468.c(a1_1467, p280.d(b_1465), (Js.n(y_1473)) - h_1472), p_1468.c(a0_1466, p281.d(b_1465), (Js.n(y_1473)) - h_1472), p_1468.c(a0_1466, p282.d(b_1465), Js.n(Js.soma(y_1473, (Object) (h_1472)))), p_1468.c(a1_1467, p283.d(b_1465), Js.n(Js.soma(y_1473, (Object) (h_1472)))), p_1468.c(a1_1467, p284.d(b_1465), Js.n(Js.soma(y_1473, (Object) (h_1472)))), p_1468.c(a0_1466, p285.d(b_1465), Js.n(Js.soma(y_1473, (Object) (h_1472)))));
{
final Arr l3785 = new Arr(new Arr((Object) (4.), (Object) (7.), (Object) (6.), (Object) (5.)), new Arr((Object) (0.), (Object) (1.), (Object) (2.), (Object) (3.)), new Arr((Object) (3.), (Object) (2.), (Object) (6.), (Object) (7.)), new Arr((Object) (1.), (Object) (0.), (Object) (4.), (Object) (5.)), new Arr((Object) (0.), (Object) (3.), (Object) (7.), (Object) (4.)), new Arr((Object) (2.), (Object) (1.), (Object) (5.), (Object) (6.)));
for (int i3785 = 0; i3785 < l3785.n; i3785++) {
final Arr F_1475 = (Arr) (l3785.a[i3785]);
final double q_1476 = ((double) q3240.Po_1459.n) / 3.;
final V3 A_1477 = (V3) (((Fn) (e_, a_) -> this.m_golpes_pecas.v_3152(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))).c(null, Js.junta(Js.esp((Arr) (V_1474.get(Js.n(F_1475.get(0.))))))));
final V3 n_1478 = ((((V3) (((Fn) (e_, a_) -> this.m_golpes_pecas.v_3152(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))).c(null, Js.junta(Js.esp((Arr) (V_1474.get(Js.n(F_1475.get(1.))))))))).sub(A_1477)).cross(((V3) (((Fn) (e_, a_) -> this.m_golpes_pecas.v_3152(Js.n(Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)))).c(null, Js.junta(Js.esp((Arr) (V_1474.get(Js.n(F_1475.get(2.))))))))).sub(A_1477))).normalize();
{
final Arr l3786 = F_1475;
for (int i3786 = 0; i3786 < l3786.n; i3786++) {
final double k_1479 = Js.n(l3786.a[i3786]);
q3240.Po_1459.push(Js.junta(Js.esp((Arr) (V_1474.get(k_1479)))));
q3240.No_1460.push((Object) (n_1478.x), (Object) (n_1478.y), (Object) (n_1478.z));
q3240.Co_1461.push(Js.junta(Js.esp(((Arr) (p286.g(b_1465))).map(((Fn) (eu3453, a3453) -> {
final Object x_1480 = Js.arg(a3453, 0);
return (Object) ((Js.n(x_1480)) / 255.);
})))));
q3240.Eo_1462.push((Object) (Js.b((Ot2 = p287.g(b_1465))) ? (Js.n(Ot2)) : 0.), Js.b((Ot3 = p288.g(b_1465))) ? Ot3 : ((Object) (0.)));
}
}
q3240.I_1463.push((Object) (q_1476), (Object) (q_1476 + 1.), (Object) (q_1476 + 2.), (Object) (q_1476), (Object) (q_1476 + 2.), (Object) (q_1476 + 3.));
}
}
}
}
}
}
q3240.g_1481 = new Geo();
q3240.g_1481.setAttribute("position", At.f32(q3240.Po_1459, 3.));
q3240.g_1481.setAttribute("normal", At.f32(q3240.No_1460, 3.));
q3240.g_1481.setAttribute("aC", At.f32(q3240.Co_1461, 3.));
q3240.g_1481.setAttribute("aE", At.f32(q3240.Eo_1462, 2.));
q3240.g_1481.setIndex(q3240.I_1463);
return Js.SEGUE;
    }

    private Object anelG_3240_2(final Q3240 q3240) {

return (Object) (q3240.g_1481);

    }

    private void inicio0() {
{
this.Z_1199 = this.m_golpes_glsl.G_950;
this.M0_1200 = this.m_golpes_pecas.Mes_1197;
this.TAU_1202 = Js.n(p2.g(this.M0_1200));
this.Lista_1208 = p8.g(this.M0_1200);
this.S_1224 = this.m_cena.S_376;
}
    }

    private void inicio1() {
{
this.Corpo_1225 = new Classe(null)
.faz(((Fn) (eu3196, a3196) -> {
final Object P_1226 = Js.arg(a3196, 0);
final Object nf_1227 = Js.arg(a3196, 1);
final Object n_1228 = Js.arg(a3196, 2);
final double m_1229 = Js.arg(a3196, 3) == null ? 20. : (Js.n(Js.arg(a3196, 3)));
Js.assign(eu3196, new Jo(F0, nf_1227, n_1228, (Object) (m_1229)));
final double V_1230 = ((Js.n(nf_1227)) * (Js.n((Js.soma(n_1228, (Object) (2.)))))) * (m_1229 + 1.);
final Arr I_1231 = new Arr();
final Object w_1232 = Js.soma(n_1228, (Object) (2.));
{
double f_1233 = 0.;
for (; (f_1233 < (Js.n(nf_1227))); f_1233 = f_1233 + 1.) {
{
double i_1234 = 0.;
for (; (i_1234 < ((Js.n(w_1232)) - 1.)); i_1234 = i_1234 + 1.) {
{
double j_1235 = 0.;
for (; (j_1235 < m_1229); j_1235 = j_1235 + 1.) {
final double a_1236 = ((((f_1233 * (Js.n(w_1232))) + i_1234)) * (m_1229 + 1.)) + j_1235;
final double b_1237 = (a_1236 + m_1229) + 1.;
I_1231.push((Object) (a_1236), (Object) (a_1236 + 1.), (Object) (b_1237), (Object) (b_1237), (Object) (a_1236 + 1.), (Object) (b_1237 + 1.));
}
}
}
}
}
}
final Geo g_1238 = (Geo) (p13.p(eu3196, new Geo()));
Js.nada((Jo) (p14.p(eu3196, new Jo(F1, At.de(new Num.F32((Object) (V_1230 * 3.)), 3.), At.de(new Num.F32((Object) (V_1230 * 3.)), 3.), At.de(new Num.F32((Object) (V_1230 * 4.)), 4.)))));
for (String s3751 : Js.nomes((Jo) (p15.g(eu3196)))) {
final String k_1239 = s3751;
Js.nada(((At) (Js.get((Jo) (p16.g(eu3196)), k_1239))).setUsage(Tc.DynamicDrawUsage));
g_1238.setAttribute(k_1239, (At) (Js.get((Jo) (p17.g(eu3196)), k_1239)));
}
g_1238.setIndex(I_1231);
Js.nada((Mesh) (p20.p(eu3196, this.m_palco.bota_3116(g_1238, this.m_fx.mat_3093(new Jo(F2, (String) (p18.g(this.Z_1199)), (String) (p19.g(this.Z_1199)), (Object) (Tc.DoubleSide))), (Object) (0.), (Object) null))));
Js.nada(((Mesh) (p21.g(eu3196))).visible = false);
return null;
}))
.m("em", ((Fn) (eu3198, a3198) -> {
final Q3198 q3198 = new Q3198();
q3198.eu_ = eu3198;
q3198.fios_1240 = Js.arg(a3198, 0);
{ final Object r_ = this.em_3198_1(q3198); if (r_ != Js.SEGUE) return r_; }
this.em_3198_2(q3198);
this.em_3198_3(q3198);
return null;
}));
}
    }

    private void inicio2() {
{
this.Punho_1359 = new Classe(null)
.faz(((Fn) (eu3200, a3200) -> {
final Object P_1360 = Js.arg(a3200, 0);
Js.nada((Mesh) (p52.p(eu3200, this.malhaV_3201((Jo) (P_1360), this.punhoG_3202(), new Jo(F3, (Object) (1.), (Object) (0.))))));
Js.nada(((Mesh) (p53.g(eu3200))).visible = false);
Js.nada((Q) (p54.p(eu3200, new Q())));
return null;
}))
.m("em", ((Fn) (eu3203, a3203) -> {
final Object base_1361 = Js.arg(a3203, 0);
final Object dir_1362 = Js.arg(a3203, 1);
final Object palma_1363 = Js.arg(a3203, 2);
final double esc_1364 = Js.arg(a3203, 3) == null ? 1. : (Js.n(Js.arg(a3203, 3)));
final double ach_1365 = Js.arg(a3203, 4) == null ? 1. : (Js.n(Js.arg(a3203, 4)));
final double te_1366 = Js.arg(a3203, 5) == null ? 0. : (Js.n(Js.arg(a3203, 5)));
Js.nada(((Mesh) (p55.g(eu3203))).visible = !(!((Js.b(base_1361)))));
if (!((Js.b(base_1361)))) {
return null;
}
final V3 Y_1367 = ((V3) (p56.c(dir_1362))).normalize();
final V3 Zz_1368 = (((V3) (p57.c(palma_1363))).addScaledVector(Y_1367, -(Js.n(p58.c(palma_1363, Y_1367))))).normalize();
final V3 X_1369 = (this.m_golpes_pecas.v_3152(0., 0., 0.)).crossVectors(Y_1367, Zz_1368);
Js.nada((((Mesh) (p59.g(eu3203))).quaternion).setFromRotationMatrix((new M4()).makeBasis(X_1369, Y_1367, Zz_1368)));
final double la_1370 = 1. / (Math.sqrt(ach_1365));
Js.nada((((Mesh) (p60.g(eu3203))).scale).set(esc_1364 * la_1370, esc_1364 * ach_1365, esc_1364 * la_1370));
Js.nada((((Mesh) (p61.g(eu3203))).position).copy(base_1361));
Js.nada(((Mesh) (p62.g(eu3203))).updateMatrixWorld(true));
p66.pd((Jo) (p65.g((Jo) (p64.g((Mesh) (p63.g(eu3203)))))), te_1366);
return null;
}));
}
{
this.Ondas_1371 = new Classe(this.m_golpes_pecas.Lista_1017)
.faz(((Fn) (eu3204, a3204) -> {
final Object P_1372 = Js.arg(a3204, 0);
final Object L_1373 = Js.arg(a3204, 1);
Js.nada(((Classe) this.m_golpes_pecas.Lista_1017).inicia(eu3204, P_1372, L_1373, this.m_golpes_pecas.grade_3187(120., 9.), new Jo(F4, ((Fn) (eu3205, a3205) -> {
final Object l_1374 = Js.arg(a3205, 0);
return new Arr((Object) (((V3) (p67.g(l_1374))).x), (Object) (((V3) (p68.g(l_1374))).y), (Object) (((V3) (p69.g(l_1374))).z), (Object) (p70.d(l_1374)));
}), ((Fn) (eu3206, a3206) -> {
final Object l_1375 = Js.arg(a3206, 0);
return new Arr((Object) (((V3) (p71.g(l_1375))).x), (Object) (((V3) (p72.g(l_1375))).y), (Object) (((V3) (p73.g(l_1375))).z), (Object) (p74.d(l_1375)));
}), ((Fn) (eu3207, a3207) -> {
double dt8;
double dt9;
final Object l_1376 = Js.arg(a3207, 0);
final Object i_1377 = Js.arg(a3207, 1);
return new Arr((Object) (!Double.isNaN((dt8 = p75.d(l_1376))) ? dt8 : 0.1), (Object) (p76.d(l_1376)), (Object) (!Double.isNaN((dt9 = p77.d(l_1376))) ? dt9 : 0.5), (Object) ((((Js.n(i_1377)) * 0.618)) % 1.));
}), ((Fn) (eu3208, a3208) -> {
double dt10;
double dt11;
double dt12;
final Object l_1378 = Js.arg(a3208, 0);
return new Arr((Object) (Js.b((dt10 = p78.d(l_1378))) ? dt10 : 0.), (Object) (!Double.isNaN((dt11 = p79.d(l_1378))) ? dt11 : 1.), (Object) (!Double.isNaN((dt12 = p80.d(l_1378))) ? dt12 : 6.));
})), new Arr(new Arr((Object) (0.), (Object) (6.), new Jo().copiaDe(this.m_palco.ALFA_732).com("side", (Object) (Tc.DoubleSide)))), (String) (p81.g(this.Z_1199)), (String) (p82.g(this.Z_1199))));
return null;
}));
}
{
this.Riscos_1379 = new Classe(this.m_golpes_pecas.Lista_1017)
.faz(((Fn) (eu3209, a3209) -> {
final Object P_1380 = Js.arg(a3209, 0);
final Object L_1381 = Js.arg(a3209, 1);
Js.nada(((Classe) this.m_golpes_pecas.Lista_1017).inicia(eu3209, P_1380, L_1381, this.m_golpes_pecas.tubo_3186(20., 5.), new Jo(F5, ((Fn) (eu3210, a3210) -> {
final Object l_1382 = Js.arg(a3210, 0);
return new Arr((Object) (((V3) (p83.g(l_1382))).x), (Object) (((V3) (p84.g(l_1382))).y), (Object) (((V3) (p85.g(l_1382))).z), (Object) (p86.d(l_1382)));
}), ((Fn) (eu3211, a3211) -> {
final Object l_1383 = Js.arg(a3211, 0);
return new Arr((Object) (((V3) (p87.g(l_1383))).x), (Object) (((V3) (p88.g(l_1383))).y), (Object) (((V3) (p89.g(l_1383))).z), (Object) (p90.d(l_1383)));
}), ((Fn) (eu3212, a3212) -> {
double dt13;
double dt14;
final Object l_1384 = Js.arg(a3212, 0);
final Object i_1385 = Js.arg(a3212, 1);
return new Arr((Object) (p91.d(l_1384)), (Object) ((((Js.n(i_1385)) * 0.618)) % 1.), (Object) (!Double.isNaN((dt13 = p92.d(l_1384))) ? dt13 : 0.1), (Object) (!Double.isNaN((dt14 = p93.d(l_1384))) ? dt14 : 2.));
})), new Arr(new Arr((Object) (0.), (Object) (5.), new Jo().copiaDe(this.m_palco.ALFA_732))), (String) (p94.g(this.Z_1199)), (String) (p95.g(this.Z_1199))));
return null;
}));
}
{
this.Rodas_1386 = new Classe(this.m_golpes_pecas.Lista_1017)
.faz(((Fn) (eu3213, a3213) -> {
final Object P_1387 = Js.arg(a3213, 0);
final Object L_1388 = Js.arg(a3213, 1);
Js.nada(((Classe) this.m_golpes_pecas.Lista_1017).inicia(eu3213, P_1387, L_1388, this.m_golpes_pecas.tubo_3186(36., 5.), new Jo(F5, ((Fn) (eu3214, a3214) -> {
final Object l_1389 = Js.arg(a3214, 0);
return new Arr((Object) (((V3) (p96.g(l_1389))).x), (Object) (((V3) (p97.g(l_1389))).y), (Object) (((V3) (p98.g(l_1389))).z), (Object) (p99.d(l_1389)));
}), ((Fn) (eu3215, a3215) -> {
final Object l_1390 = Js.arg(a3215, 0);
return new Arr((Object) (p100.d(l_1390)), (Object) (p101.d(l_1390)), (Object) (p102.d(l_1390)), (Object) (p103.d(l_1390)));
}), ((Fn) (eu3216, a3216) -> {
double dt15;
double dt16;
final Object l_1391 = Js.arg(a3216, 0);
return new Arr((Object) (p104.d(l_1391)), (Object) (p105.d(l_1391)), (Object) (Js.b((dt15 = p106.d(l_1391))) ? dt15 : 0.), (Object) (!Double.isNaN((dt16 = p107.d(l_1391))) ? dt16 : 2.));
})), new Arr(new Arr((Object) (0.), (Object) (5.), new Jo().copiaDe(this.m_palco.ALFA_732))), (String) (p108.g(this.Z_1199)), (String) (p109.g(this.Z_1199))));
Js.nada((Jo) (p111.p((Jo) (p110.g(eu3213)), new Jo(F6, this.m_golpes_pecas.v_3152(0., 0., 0.)))));
Js.nada(((Arr) (p112.g(eu3213))).forEach(((Fn) (eu3217, a3217) -> {
final Object m_1392 = Js.arg(a3217, 0);
return (Jo) (p116.p(((Mat) (p113.g(m_1392))).uniforms, (Jo) (p115.g((Jo) (p114.g(eu3213))))));
})));
return null;
}));
}
{
this.Folhas_1393 = new Classe(null)
.faz(((Fn) (eu3218, a3218) -> {
final Object P_1394 = Js.arg(a3218, 0);
final Object L_1395 = Js.arg(a3218, 1);
final Object c_1396 = Js.arg(a3218, 2);
final Object fim_1397 = Js.arg(a3218, 3);
final Geo g_1398 = Geo.plano(2., 2., 2., 1.);
final Jo A_1399 = new Jo(F7, new Num.F32((Object) ((Js.tam(L_1395)) * 4.)), new Num.F32((Object) ((Js.tam(L_1395)) * 4.)));
p117.c(L_1395, ((Fn) (eu3219, a3219) -> {
Object Ot17 = null;
final Object l_1400 = Js.arg(a3219, 0);
final Object i_1401 = Js.arg(a3219, 1);
Js.nada(((Num.F32) (p118.g(A_1399))).set(new Arr((Object) (p119.d(l_1400)), (Object) (p120.d(l_1400)), Js.b((Ot17 = p121.g(l_1400))) ? Ot17 : ((Object) (0.)), (Object) (p122.d(l_1400))), (Js.n(i_1401)) * 4.));
Js.nada(((Num.F32) (p123.g(A_1399))).set(new Arr((Object) (p124.d(l_1400)), (Object) (p125.d(l_1400)), (Object) (p126.d(l_1400)), (Object) ((((Js.n(i_1401)) * 0.618)) % 1.)), (Js.n(i_1401)) * 4.));
return null;
}));
final Jo q_1402 = (Jo) (p127.p(eu3218, new Jo(F8, new Jo(F6, (Object) (0.)), new Jo(F6, fim_1397), new Jo(F6, c_1396))));
Js.nada((Mesh) (p132.p(eu3218, this.m_palco.bota_3116(this.m_golpes_pecas.inst_3158(g_1398, new Jo(F7, At.copia((Num.F32) (p128.g(A_1399)), 4.), At.copia((Num.F32) (p129.g(A_1399)), 4.)), Js.tam(L_1395)), this.m_fx.mat_3093(new Jo(F9, (String) (p130.g(this.Z_1199)), (String) (p131.g(this.Z_1199)), q_1402, (Object) (Tc.DoubleSide))), (Object) (0.), (Object) null))));
p133.p(eu3218, fim_1397);
return null;
}))
.m("em", ((Fn) (eu3220, a3220) -> {
final Object t_1403 = Js.arg(a3220, 0);
p136.p((Jo) (p135.g((Jo) (p134.g(eu3220)))), t_1403);
Js.nada(((Mesh) (p137.g(eu3220))).visible = (Js.n(t_1403)) < ((p138.d(eu3220)) + 2.6));
return null;
}));
}
    }

    private void inicio3() {
{
this.Helice_1404 = new Classe(null)
.faz(((Fn) (eu3221, a3221) -> {
final Object P_1405 = Js.arg(a3221, 0);
final double sem_1406 = Js.arg(a3221, 1) == null ? 1. : (Js.n(Js.arg(a3221, 1)));
final Geo g_1407 = Geo.anel(0.02, 1., 120., 10.);
final Jo q_1408 = (Jo) (p139.p(eu3221, new Jo(F10, new Jo(F6, this.m_golpes_pecas.v_3152(0., 0., 0.)), new Jo(F6, (Object) (1.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (sem_1406)), new Jo(F6, (Object) (1.)))));
Js.nada((Mesh) (p142.p(eu3221, this.m_golpes_pecas.so_3178((Jo) (P_1405), g_1407, (String) (p140.g(this.Z_1199)), (String) (p141.g(this.Z_1199)), q_1408, 5., new Jo(F11, (Object) (Tc.DoubleSide))))));
return null;
}));
}
{
this.Funil_1409 = new Classe(null)
.faz(((Fn) (eu3222, a3222) -> {
final Object P_1410 = Js.arg(a3222, 0);
final Object sem_1411 = Js.arg(a3222, 1);
final double ordem_1412 = Js.arg(a3222, 2) == null ? 4. : (Js.n(Js.arg(a3222, 2)));
final Jo q_1413 = (Jo) (p143.p(eu3222, new Jo(F12, new Jo(F6, this.m_golpes_pecas.v_3152(0., 0., 0.)), new Jo(F6, (Object) (1.)), new Jo(F6, (Object) (1.)), new Jo(F6, sem_1411), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)))));
Js.nada((Mesh) (p146.p(eu3222, this.m_golpes_pecas.so_3178((Jo) (P_1410), this.m_golpes_pecas.grade_3187(96., 24.), (String) (p144.g(this.Z_1199)), (String) (p145.g(this.Z_1199)), q_1413, ordem_1412, new Jo(F11, (Object) (Tc.DoubleSide))))));
return null;
}));
}
{
this.Chapa_1414 = new Classe(null)
.faz(((Fn) (eu3223, a3223) -> {
final Object P_1415 = Js.arg(a3223, 0);
final Object De_1416 = Js.arg(a3223, 1);
final Jo q_1417 = (Jo) (p147.p(eu3223, new Jo(F13, new Jo(F6, Js.from(new Jo(F14, (Object) (8.)), ((Fn) (eu3224, a3224) -> {
Object Ot18 = null;
final Object __1418 = Js.arg(a3224, 0);
final Object i_1419 = Js.arg(a3224, 1);
return (V4) Js.espalha(new V4(), Js.junta(Js.esp((((Ot18 = (Arr) (Js.get(De_1416, i_1419)))) != null ? ((Arr) (Ot18)) : (new Arr((Object) (0.), (Object) (0.), (Object) (99.), (Object) (0.)))))));
}))), new Jo(F6, new V4(0.2, 0.7, 9., 0.7)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (0.)))));
Js.nada((Mesh) (p150.p(eu3223, this.m_palco.bota_3116(this.m_golpes_pecas.grade_3187(110., 80.), this.m_fx.mat_3093(new Jo(F9, (String) (p148.g(this.Z_1199)), (String) (p149.g(this.Z_1199)), q_1417, (Object) (Tc.DoubleSide))), (Object) (0.), (Object) null))));
Js.nada(((Mesh) (p151.g(eu3223))).visible = false);
Js.nada((Mesh) (p155.p(eu3223, this.m_golpes_pecas.so_3178((Jo) (P_1415), ((Mesh) (p152.g(eu3223))).geometry, (String) (p153.g(this.Z_1199)), this.m_golpes_pecas.def_3160((String) (p154.g(this.Z_1199)), new Jo(F15, (Object) (1.))), q_1417, 5., new Jo(F11, (Object) (Tc.DoubleSide))))));
return null;
}))
.m("mostra", ((Fn) (eu3225, a3225) -> {
final Object o_1420 = Js.arg(a3225, 0);
final boolean e_1421 = Js.eq((String) (p156.g(this.m_palco.estado_563)), "olhos");
Js.nada(((Mesh) (p157.g(eu3225))).visible = Js.b(Js.b(o_1420) ? ((Object) (!(e_1421))) : o_1420));
Js.nada(((Mesh) (p158.g(eu3225))).visible = Js.b(Js.b(o_1420) ? ((Object) (e_1421)) : o_1420));
return null;
}))
.m("ponto", ((Fn) (eu3226, a3226) -> {
final Object px_1422 = Js.arg(a3226, 0);
final Object py_1423 = Js.arg(a3226, 1);
final V4 d3752 = (V4) (p161.g((Jo) (p160.g((Jo) (p159.g(eu3226))))));
final double W_1424 = d3752.x;
final double H_1425 = d3752.y;
final double R_1426 = d3752.z;
final double b_1427 = d3752.w;
final double a_1428 = p164.d((Jo) (p163.g((Jo) (p162.g(eu3226)))));
final double k_1429 = ((Js.n(py_1423)) * 2.) - 1.;
final double u_1430 = 1. - ((Js.n(px_1422)) * (Js.n(px_1422)));
final double x_1431 = ((Js.n(px_1422)) * W_1424) * ((1. - ((0.13 * a_1428) * ((1. - (k_1429 * k_1429))))));
final double th_1432 = x_1431 / R_1426;
return this.m_golpes_pecas.v_3152((Js.sin(th_1432)) * R_1426, (b_1427 + ((Js.n(py_1423)) * H_1425)) + ((a_1428 * u_1430) * (((0.46 * (Js.pow(((1. - (Js.n(py_1423)))), 2.))) - ((0.3 * (Js.n(py_1423))) * (Js.n(py_1423)))))), (((((Js.cos(th_1432)) * R_1426) - R_1426) + (this.m_palco.mx_3102(0.16, 0.95, a_1428))) - ((0.175 * a_1428) * (Js.pow((((Math.abs((Js.n(py_1423)) - 0.45)) * 1.6)), 2.)))) + (p167.d((Jo) (p166.g((Jo) (p165.g(eu3226)))))));
}));
}
{
this.Bolas_1433 = new Classe(null)
.faz(((Fn) (eu3228, a3228) -> {
final Object P_1434 = Js.arg(a3228, 0);
final Object n_1435 = Js.arg(a3228, 1);
p168.p(eu3228, n_1435);
Js.nada((At) (p169.p(eu3228, At.copia(new Num.F32((Object) ((Js.n(n_1435)) * 4.)), 4.))));
Js.nada((At) (p170.p(eu3228, At.copia(new Num.F32((Object) ((Js.n(n_1435)) * 2.)), 2.))));
final Geo g_1436 = this.m_golpes_pecas.inst_3158(Geo.icosaedro(1., 4.), new Jo(F7, (At) (p171.g(eu3228)), (At) (p172.g(eu3228))), Js.n(n_1435));
Js.nada((Arr) (p175.p(eu3228, (new Arr(new Arr((Object) (1.), (Object) (6.), new Jo().copiaDe(this.m_palco.ALFA_732)), new Arr((Object) (0.), (Object) (0.), new Jo()))).map(((Fn) (eu3229, a3229) -> {
final Object a3229_0 = Js.arg(a3229, 0);
final double c_1437 = Js.n(Js.get(a3229_0, 0.));
final double o_1438 = Js.n(Js.get(a3229_0, 1.));
final Jo k_1439 = (Jo) (Js.get(a3229_0, 2.));
return this.m_palco.bota_3116(g_1436, this.m_fx.mat_3093(new Jo().com("vertexShader", this.m_golpes_pecas.def_3160((String) (p173.g(this.Z_1199)), new Jo(F16, (Object) (c_1437)))).com("fragmentShader", this.m_golpes_pecas.def_3160((String) (p174.g(this.Z_1199)), new Jo(F16, (Object) (c_1437)))).copiaDe(k_1439)), (Object) (o_1438), (Object) null);
})))));
return null;
}))
.m("em", ((Fn) (eu3230, a3230) -> {
final Object L_1440 = Js.arg(a3230, 0);
{
double i_1441 = 0.;
for (; (i_1441 < (p183.d(eu3230))); i_1441 = i_1441 + 1.) {
final Jo l_1442 = (Jo) (Js.get(L_1440, i_1441));
Js.nada((((At) (p176.g(eu3230))).array).set(((l_1442) != null) ? (new Arr((Object) (((V3) (p177.g(l_1442))).x), (Object) (((V3) (p178.g(l_1442))).y), (Object) (((V3) (p179.g(l_1442))).z), (Object) (p180.d(l_1442)))) : (new Arr((Object) (0.), (Object) (-99.), (Object) (0.), (Object) (0.))), i_1441 * 4.));
Js.nada((((At) (p181.g(eu3230))).array).set(new Arr((Object) (((l_1442) != null) ? (p182.d(l_1442)) : 1.), (Object) (i_1441 * 0.37)), i_1441 * 2.));
}
}
Js.nada(((At) (p184.g(eu3230))).needsUpdate = ((At) (p185.g(eu3230))).needsUpdate = true);
Js.nada(((Arr) (p186.g(eu3230))).forEach(((Fn) (eu3231, a3231) -> {
final Object m_1443 = Js.arg(a3231, 0);
return (Object) (Js.b(p188.p(m_1443, (Object) (Js.b(p187.c(L_1440, ((Fn) (e_, a_) -> (Object) Js.b(a_[0]))))))));
})));
return null;
}));
}
    }

    private void inicio4() {
{
this.Fenda_1444 = new Classe(null)
.faz(((Fn) (eu3232, a3232) -> {
final Object P_1445 = Js.arg(a3232, 0);
final Jo c_1446 = new Jo(F17, new Jo(F6, this.m_golpes_pecas.v_3152(0., 0., 0.)), new Jo(F6, this.m_golpes_pecas.v_3152(0., 1., 0.)));
Js.nada((Jo) (p189.p(eu3232, c_1446)));
final Jo a_1447 = (Jo) (p190.p(eu3232, new Jo().copiaDe(c_1446).com("uRa", new Jo(F6, (Object) (1.))).com("uCh", new Jo(F6, (Object) (0.34))).com("uForca", new Jo(F6, (Object) (1.)))));
final Jo d_1448 = (Jo) (p191.p(eu3232, new Jo().copiaDe(c_1446).com("uRa", new Jo(F6, (Object) (4.))).com("uForca", new Jo(F6, (Object) (1.))).com("uPu", new Jo(F6, (Object) (0.))).com("uMio", new Jo(F6, (Object) (0.3)))));
Js.nada((Mesh) (p194.p(eu3232, this.m_palco.bota_3116(Geo.icosaedro(1., 16.), this.m_fx.mat_3093(new Jo(F18, (String) (p192.g(this.Z_1199)), (String) (p193.g(this.Z_1199)), a_1447)), (Object) (0.), (Object) null))));
Js.nada((Mesh) (p197.p(eu3232, this.m_golpes_pecas.so_3178((Jo) (P_1445), Geo.anel(0.02, 1., 140., 16.), (String) (p195.g(this.Z_1199)), (String) (p196.g(this.Z_1199)), d_1448, 4., new Jo(F11, (Object) (Tc.DoubleSide))))));
return null;
}))
.m("em", ((Fn) (eu3233, a3233) -> {
final Object on_1449 = Js.arg(a3233, 0);
final Object c_1450 = Js.arg(a3233, 1);
final Object n_1451 = Js.arg(a3233, 2);
final Object r_1452 = Js.arg(a3233, 3);
final Object R_1453 = Js.arg(a3233, 4);
final Object f_1454 = Js.arg(a3233, 5);
final Object pu_1455 = Js.arg(a3233, 6);
Js.nada(((Mesh) (p198.g(eu3233))).visible = Js.b(Js.b(on_1449) ? ((Object) ((Js.n(r_1452)) > 0.01)) : on_1449));
Js.nada(((Mesh) (p199.g(eu3233))).visible = Js.b(Js.b(on_1449) ? ((Object) ((Js.n(f_1454)) > 0.01)) : on_1449));
if (!((Js.b(on_1449)))) {
return null;
}
Js.nada(((V3) (p202.g((Jo) (p201.g((Jo) (p200.g(eu3233))))))).copy(c_1450));
Js.nada(((V3) (p205.g((Jo) (p204.g((Jo) (p203.g(eu3233))))))).copy(n_1451));
p208.pd((Jo) (p207.g((Jo) (p206.g(eu3233)))), Math.max(Js.n(r_1452), 0.001));
p211.p((Jo) (p210.g((Jo) (p209.g(eu3233)))), f_1454);
p214.p((Jo) (p213.g((Jo) (p212.g(eu3233)))), R_1453);
p217.p((Jo) (p216.g((Jo) (p215.g(eu3233)))), f_1454);
p220.p((Jo) (p219.g((Jo) (p218.g(eu3233)))), pu_1455);
p223.pd((Jo) (p222.g((Jo) (p221.g(eu3233)))), (Js.n(r_1452)) / (Math.max(Js.n(R_1453), 0.01)));
return null;
}));
}
{
this.Jorro_1495 = new Classe(null)
.faz(((Fn) (eu3234, a3234) -> {
final Object P_1496 = Js.arg(a3234, 0);
final Object L_1497 = Js.arg(a3234, 1);
Js.nada((Arr) (p235.p(eu3234, (Arr) (p224.c(L_1497, ((Fn) (eu3235, a3235) -> {
final Object l_1498 = Js.arg(a3235, 0);
final Jo q_1499 = new Jo(F19, new Jo(F6, (V3) (p225.g(l_1498))), new Jo(F6, (Object) (p226.d(l_1498))), new Jo(F6, (Object) (p227.d(l_1498))), new Jo(F6, (Object) (0.)), new Jo(F6, (Object) (p228.d(l_1498))), new Jo(F6, (Object) (p229.d(l_1498))), new Jo(F6, (Object) (p230.d(l_1498))), new Jo(F6, (Object) (p231.d(l_1498))), new Jo(F6, (Object) (p232.d(l_1498))));
return new Jo().copiaDe(l_1498).com("q", q_1499).com("m", this.m_golpes_pecas.so_3178((Jo) (P_1496), this.m_golpes_pecas.grade_3187(72., 40.), (String) (p233.g(this.Z_1199)), (String) (p234.g(this.Z_1199)), q_1499, 6., new Jo(F11, (Object) (Tc.DoubleSide))));
}))))));
return null;
}))
.m("em", ((Fn) (eu3236, a3236) -> {
final Object t_1500 = Js.arg(a3236, 0);
{
final Arr l3753 = (Arr) (p236.g(eu3236));
for (int i3753 = 0; i3753 < l3753.n; i3753++) {
final Jo l_1501 = (Jo) (l3753.a[i3753]);
final double k_1502 = (Js.n(t_1500)) - (p237.d(l_1501));
Js.nada(((Mesh) (p238.g(l_1501))).visible = (k_1502 > 0.) && (k_1502 < (p239.d(l_1501))));
p242.pd((Jo) (p241.g((Jo) (p240.g(l_1501)))), k_1502);
}
}
return null;
}));
}
{
this.PART_1503 = new Arr("head", "body", "armR", "armL", "legR", "legL");
}
{
this.PE_1529 = (Jo) ((new Arr(new Jo(F20, new Arr((Object) (24.), (Object) (-66.)), new Arr((Object) (-40.), (Object) (-52.))))).get(0.));
}
{
Js.nada((Jo) Js.assign(this.M0_1200, new Jo(F21, this.Corpo_1225, ((Fn) (e_, a_) -> this.membro_3238((V3) (Js.arg(a_, 0)),(V3) (Js.arg(a_, 1)),Js.arg(a_, 2))), ((Fn) (e_, a_) -> this.voxels_3239((Arr) (Js.arg(a_, 0)),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.malhaV_3201((Jo) (Js.arg(a_, 0)),(Geo) (Js.arg(a_, 1)),Js.arg(a_, 2))), this.Punho_1359, this.Ondas_1371, this.Riscos_1379, this.Rodas_1386, this.Folhas_1393, this.Helice_1404, this.Funil_1409, this.Chapa_1414, this.Bolas_1433, this.Fenda_1444, ((Fn) (e_, a_) -> this.anelG_3240(Js.n(Js.arg(a_, 0)),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.aparelho_3241((Jo) (Js.arg(a_, 0)))), this.Jorro_1495, ((Fn) (e_, a_) -> this.mostra_3242((Jo) (Js.arg(a_, 0)),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.pt_3243((Jo) (Js.arg(a_, 0)),(String) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)),Js.n(Js.arg(a_, 3)),Js.n(Js.arg(a_, 4)))), ((Fn) (e_, a_) -> this.ombro_3244((Jo) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.pulso_3245((Jo) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.mao_3246((Jo) (Js.arg(a_, 0)),Js.n(Js.arg(a_, 1)))), ((Fn) (e_, a_) -> this.lado_3247((Jo) (Js.arg(a_, 0)),Js.arg(a_, 1))), ((Fn) (e_, a_) -> this.frente_3248(Js.arg(a_, 0),Js.arg(a_, 1))), this.PE_1529, ((Fn) (e_, a_) -> this.gente_3249((Jo) (Js.arg(a_, 0)),(Jo) (Js.arg(a_, 1)),Js.n(Js.arg(a_, 2)),Js.n(Js.arg(a_, 3)),Js.n(Js.arg(a_, 4)),Js.n(Js.arg(a_, 5)),Js.arg(a_, 6))))));
}
    }
}
