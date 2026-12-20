from unittest.mock import patch, MagicMock
from src.notifier import send_registration_notification


def test_send_notification_calls_webhook():
    registrant = {
        "name": "Alice Smith",
        "car_class": "STR",
        "car_number": "42",
        "year": "2019",
        "make": "Mazda",
        "model": "MX-5",
        "photo_url": "https://example.com/car.jpg",
    }
    with patch("src.notifier.DiscordWebhook") as MockWebhook:
        mock_instance = MagicMock()
        MockWebhook.return_value = mock_instance
        mock_embed = MagicMock()
        with patch("src.notifier.DiscordEmbed", return_value=mock_embed):
            send_registration_notification(
                webhook_url="https://discord.com/api/webhooks/test",
                event_name="2026 SCCA Spring AutoX",
                event_date="2026-05-10",
                event_url="https://www.motorsportreg.com/events/test",
                registrant=registrant,
            )
        MockWebhook.assert_called_once_with(
            url="https://discord.com/api/webhooks/test", embeds=[mock_embed]
        )
        mock_instance.execute.assert_called_once()


def test_send_notification_no_photo():
    registrant = {
        "name": "Bob Jones",
        "car_class": "CS",
        "car_number": "99",
        "year": "2021",
        "make": "Honda",
        "model": "Civic",
        "photo_url": None,
    }
    with patch("src.notifier.DiscordWebhook") as MockWebhook:
        mock_instance = MagicMock()
        MockWebhook.return_value = mock_instance
        mock_embed = MagicMock()
        with patch("src.notifier.DiscordEmbed", return_value=mock_embed):
            send_registration_notification(
                webhook_url="https://discord.com/api/webhooks/test",
                event_name="2026 SCCA Spring AutoX",
                event_date="2026-05-10",
                event_url="https://www.motorsportreg.com/events/test",
                registrant=registrant,
            )
        mock_embed.set_thumbnail.assert_not_called()
        mock_instance.execute.assert_called_once()
