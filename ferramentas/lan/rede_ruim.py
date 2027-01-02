"""Uma internet ruim entre o convidado e o mundo aberto na LAN.

python3 rede_ruim.py <porta do convidado> <porta do mundo> <ida ms> <oscila ms> <perda %> <kB/s, 0 = sem limite> [saida.csv]

O jogo usa TCP: pacote perdido não some, ele segura todos os de trás até chegar de novo. A perda aqui faz isso. O csv conta os bytes que o
convidado recebeu e mandou a cada 50 ms.
"""
import asyncio, random, sys, time

entra, sai, ida, oscila, perda, banda = int(sys.argv[1]), int(sys.argv[2]), *map(float, sys.argv[3:7])
saida = sys.argv[7] if len(sys.argv) > 7 else None
conta, zero = {}, time.time()
r = random.Random(7)


async def leva(de, pra, lado):
    fila, ultimo, livre = asyncio.Queue(2000), 0., 0.

    async def solta():
        while True:
            hora, dados = await fila.get()
            if dados is None:
                pra.close()
                return
            await asyncio.sleep(max(0, hora - time.time()))
            pra.write(dados)
            await pra.drain()
    tarefa = asyncio.create_task(solta())
    try:
        while dados := await de.read(1460 * 4):
            agora = time.time()
            k = int((agora - zero) * 20)
            c = conta.setdefault(k, [0, 0])
            c[lado] += len(dados)
            hora = agora + (ida + r.random() * oscila) / 1000
            if banda:
                livre = max(livre, agora) + len(dados) / (banda * 1000)
                hora += livre - agora
            for _ in range(0, len(dados), 1460):
                if r.random() * 100 < perda:
                    hora += max(.2, ida * 2.2 / 1000)
            ultimo = max(ultimo, hora)
            await fila.put((ultimo, dados))
    except ConnectionError:
        pass
    await fila.put((0, None))
    await asyncio.gather(tarefa, return_exceptions=True)


async def um(de, pra):
    de2, pra2 = await asyncio.open_connection('127.0.0.1', sai)
    await asyncio.gather(leva(de2, pra, 0), leva(de, pra2, 1))


async def main():
    s = await asyncio.start_server(um, '127.0.0.1', entra)
    async with s:
        while True:
            await asyncio.sleep(2)
            if saida:
                with open(saida, 'w') as f:
                    for k in sorted(conta):
                        f.write(f'{zero + k / 20:.2f},{conta[k][0]},{conta[k][1]}\n')
asyncio.run(main())
