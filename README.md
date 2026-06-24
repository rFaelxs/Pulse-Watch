# 📡 PulseWatch

> Plataforma de monitoramento de saúde de APIs e microsserviços, construída do zero com Laravel — sem depender de soluções prontas como Grafana ou Prometheus.

PulseWatch verifica periodicamente a disponibilidade e a performance dos seus serviços, detecta incidentes automaticamente e te avisa em tempo real via Telegram, E-mail ou WhatsApp antes que o problema chegue ao cliente.

Este projeto foi construído como parte de um estudo aprofundado de **observabilidade, agendamento de tarefas, processamento assíncrono e sistemas de alerta** em Laravel.

---

## ✨ Funcionalidades

- ✅ Cadastro de serviços/endpoints a serem monitorados
- 🔄 Checagens automáticas (ping) em intervalos configuráveis por serviço
- 📊 Coleta de métricas: tempo de resposta, status code, disponibilidade
- 🚨 Detecção automática de incidentes (com regra de falhas consecutivas, evitando alarme falso)
- 🔔 Notificações multi-canal: E-mail, Telegram e WhatsApp
- 📈 Dashboard com uptime % (24h / 7 dias / 30 dias) e histórico de latência
- 🕓 Histórico completo de incidentes por serviço

---

## 🧠 Motivação

Este projeto nasceu da vontade de entender, na prática, como ferramentas de observabilidade funcionam por baixo dos panos: como dados de métricas são coletados, como decidir o que é "ruído" vs. um incidente real, e como construir um pipeline de alertas confiável — tudo construído do zero, sem depender de soluções prontas como Grafana ou Prometheus.

---

## 🛠️ Stack utilizada

- **PHP 8.3** + **Laravel 11**
- **Livewire** — dashboard reativo sem necessidade de SPA separado
- **MySQL** — persistência de serviços, checks e incidentes
- **Redis** — cache e driver de filas
- **Laravel Queues** — processamento assíncrono das checagens HTTP
- **Laravel Scheduler** — agendamento dos pings
- **Docker + Laravel Sail** — ambiente de desenvolvimento

---

## 🚀 Como rodar o projeto localmente

### Pré-requisitos

- [Docker](https://www.docker.com/) e Docker Compose instalados
- Composer (apenas para a instalação inicial, caso não use o instalador via Docker)

### Passo a passo

```bash
# 1. Clone o repositório
git clone https://github.com/rfaelxs/pulsewatch.git
cd pulsewatch

# 2. Copie o arquivo de variáveis de ambiente
cp .env.example .env

# 3. Instale as dependências via Docker (sem precisar de PHP local)
docker run --rm \
    -u "$(id -u):$(id -g)" \
    -v "$(pwd):/var/www/html" \
    -w /var/www/html \
    laravelsail/php83-composer:latest \
    composer install --ignore-platform-reqs

# 4. Suba os containers (app, mysql, redis, queue worker)
./vendor/bin/sail up -d

# 5. Gere a chave da aplicação
./vendor/bin/sail artisan key:generate

# 6. Rode as migrations e seeders
./vendor/bin/sail artisan migrate --seed

# 7. Acesse
# http://localhost
```

### Subindo o worker de filas e o scheduler

O Sail já sobe um container de queue worker automaticamente. Para o agendador de checagens funcionar continuamente em desenvolvimento, rode em um terminal separado:

```bash
./vendor/bin/sail artisan schedule:work
```

---

## ⚙️ Configuração

Edite o `.env` com as credenciais necessárias para os canais de alerta que você for usar:

```env
# Telegram
TELEGRAM_BOT_TOKEN=seu-token-aqui

# E-mail (qualquer driver SMTP)
MAIL_MAILER=smtp
MAIL_HOST=
MAIL_PORT=
MAIL_USERNAME=
MAIL_PASSWORD=

# WhatsApp (via Twilio, opcional)
TWILIO_SID=
TWILIO_TOKEN=
TWILIO_WHATSAPP_FROM=
```

Os canais de alerta de cada serviço (Telegram, E-mail, WhatsApp) são configurados individualmente pelo dashboard, na tela de edição do serviço.

---

## 📁 Estrutura do projeto (visão geral)

```
app/
├── Console/Commands/CheckServices.php      # Dispara as checagens agendadas
├── Jobs/CheckServiceHealth.php             # Faz o ping HTTP e registra o resultado
├── Actions/IncidentManager.php             # Lógica de abertura/fechamento de incidentes
├── Notifications/ServiceIncidentNotification.php
├── Notifications/Channels/TelegramChannel.php
├── Models/
│   ├── Service.php
│   ├── Check.php
│   ├── Incident.php
│   └── AlertChannel.php
└── Livewire/
    ├── ServicesOverview.php
    └── ServiceDetail.php
```

---

## 🗺️ Roadmap

- [ ] Modelagem de dados e setup do projeto
- [ ] Ping engine assíncrono via Jobs + Scheduler
- [ ] Detecção automática de incidentes
- [ ] Notificações via E-mail e Telegram
- [ ] Notificações via WhatsApp
- [ ] Página pública de status (estilo status.io)
- [ ] Exportação de relatórios de uptime em PDF

Acompanhe o board completo em [GitHub Projects](#).

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.