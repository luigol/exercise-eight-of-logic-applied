# Negacao

marcou = False
naoMarcou = not marcou # not False = True (1)

titular = True
reserva = not titular # not True = False (0)

# Conjuncao

venceu = True
semCartao = True
destaque = venceu and semCartao # True and True = True (1)

perdeu = False
emCasa = True
favorito = perdeu and emCasa # False and True = False (0)

# Disjuncao

suspenso = False
lesionado = True
fora = suspenso or lesionado # False or True = True (1)

expulso = False
machucado = False
desfalque = expulso or machucado # False or False = False (0)
