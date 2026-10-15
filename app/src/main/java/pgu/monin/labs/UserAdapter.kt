package pgu.monin.labs

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class UserAdapter(
    private val context: Context,
    private val users: MutableList<User>
) : BaseAdapter() {

    override fun getCount(): Int = users.size
    override fun getItem(position: Int): User = users[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_user, parent, false)

        val user = users[position]

        val avatar = view.findViewById<ImageView>(R.id.imageAvatar)
        val name = view.findViewById<TextView>(R.id.itemContent)

        avatar.setBackgroundColor(user.avatarColor)
        name.text = user.name

        return view
    }
}