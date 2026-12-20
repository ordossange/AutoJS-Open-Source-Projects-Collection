import logging
from discord_webhook import DiscordWebhook, DiscordEmbed

logger = logging.getLogger(__name__)


def send_registration_notification(
    webhook_url: str,
    event_name: str,
    event_date: str,
    event_url: str,
    registrant: dict,
) -> None:
    """Send a Discord embed notification for a new registrant."""
    embed = DiscordEmbed(
        title=f"New Registration — {event_name}",
        color="03b2f8",
        url=event_url,
    )
    embed.add_embed_field(name="Name", value=registrant["name"] or "—", inline=True)
    embed.add_embed_field(name="Class", value=registrant["car_class"] or "—", inline=True)
    embed.add_embed_field(name="Car #", value=registrant["car_number"] or "—", inline=True)

    vehicle = " ".join(filter(None, [registrant.get("year"), registrant.get("make"), registrant.get("model")]))
    embed.add_embed_field(name="Vehicle", value=vehicle or "—", inline=False)

    if registrant.get("hometown"):
        embed.add_embed_field(name="Hometown", value=registrant["hometown"], inline=True)
    if registrant.get("sponsor"):
        embed.add_embed_field(name="Sponsor", value=registrant["sponsor"], inline=True)

    # Car photo as main image, driver photo as thumbnail
    if registrant.get("photo_url"):
        embed.set_image(url=registrant["photo_url"])
    if registrant.get("driver_photo_url"):
        embed.set_thumbnail(url=registrant["driver_photo_url"])
    elif registrant.get("photo_url") and not registrant.get("driver_photo_url"):
        embed.set_thumbnail(url=registrant["photo_url"])

    embed.set_footer(text=f"Event date: {event_date} • motorsportreg.com")

    webhook = DiscordWebhook(url=webhook_url, embeds=[embed])
    try:
        response = webhook.execute()
        if response.status_code not in (200, 204):
            raise RuntimeError(f"Webhook returned {response.status_code}")
    except Exception as e:
        logger.error(f"Failed to send Discord notification: {e}")
        raise
